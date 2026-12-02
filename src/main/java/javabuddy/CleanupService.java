/* Built By SpiderX */

package javabuddy;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.LinkOption;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;

public class CleanupService {

    private final Path tempDirectory;

    public CleanupService() {

        this.tempDirectory = Paths.get(
                System.getProperty("java.io.tmpdir")
        ).toAbsolutePath().normalize();
    }

    public List<Path> findOldFiles(int olderThanHours)
            throws CleanupException {

        if (olderThanHours < 1) {
            throw new CleanupException(
                    "Minimum file age must be at least one hour.");
        }

        if (!Files.isDirectory(tempDirectory)) {
            throw new CleanupException("Temporary directory is unavailable.");
        }

        List<Path> eligibleFiles = new ArrayList<>();

        long cutoffTime = System.currentTimeMillis()
                - (olderThanHours * 60L * 60L * 1000L);

        try (DirectoryStream<Path> stream =
                     Files.newDirectoryStream(tempDirectory)) {

            for (Path file : stream) {

                try {

                    if (Files.isRegularFile(file, LinkOption.NOFOLLOW_LINKS)
                            && Files.getLastModifiedTime(
                                    file, LinkOption.NOFOLLOW_LINKS
                            ).toMillis() < cutoffTime) {

                        eligibleFiles.add(file);
                    }

                } catch (IOException | SecurityException ignored) {
                }
            }

        } catch (IOException | SecurityException e) {
            throw new CleanupException("Unable to scan temporary directory.", e);
        }

        return eligibleFiles;
    }

    public void deleteFiles(List<Path> files)
            throws CleanupException {

        if (files == null) {
            throw new CleanupException("Invalid cleanup file list.");
        }

        int deleted = 0;
        int skipped = 0;
        long recoveredBytes = 0;

        for (Path file : files) {

            try {

                Path safePath = file.toAbsolutePath().normalize();

                
                if (!tempDirectory.equals(safePath.getParent())
                        || Files.isSymbolicLink(safePath)
                        || !Files.isRegularFile(safePath, LinkOption.NOFOLLOW_LINKS)) {

                    skipped++;
                    continue;
                }

                long size = Files.size(safePath);

                if (Files.deleteIfExists(safePath)) {
                    deleted++;
                    recoveredBytes += size;
                } else {
                    skipped++;
                }

            } catch (IOException | SecurityException e) {
                skipped++;
            }
        }

        System.out.println("\n========== CLEANUP REPORT ==========");
        System.out.println("Files deleted: " + deleted);
        System.out.println("Files skipped: " + skipped);
        System.out.println("Space recovered: "
                + recoveredBytes / 1024 / 1024 + " MB");
    }
}
