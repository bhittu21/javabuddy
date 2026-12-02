/* Built By SpiderX */

package javabuddy;

import java.nio.file.Path;
import java.util.List;

public class SchedulerService extends Thread {

    private final CleanupService cleanupService;
    private final int olderThanHours;
    private final long intervalMillis;

    private volatile boolean running = true;

    public SchedulerService(
            CleanupService cleanupService,
            int olderThanHours,
            long intervalMillis) {

        this.cleanupService = cleanupService;
        this.olderThanHours = olderThanHours;
        this.intervalMillis = intervalMillis;

        this.setName("JavaBuddy-Cleanup");
        this.setDaemon(true);
    }

    @Override
    public void run() {

        System.out.println("\n[Scheduler] Background cleanup started.");

        while (running) {

            try {

                Thread.sleep(intervalMillis);

                if (!running) {
                    break;
                }

                System.out.println("\n[Scheduler] Scanning temporary files...");

                List<Path> files = cleanupService.findOldFiles(olderThanHours);

                if (files.isEmpty()) {
                    System.out.println("[Scheduler] No eligible files found.");
                } else {
                    cleanupService.deleteFiles(files);
                }

            } catch (InterruptedException e) {

                if (!running) {
                    break;
                }

                Thread.currentThread().interrupt();
                break;

            } catch (CleanupException e) {

                System.out.println("[Scheduler Error] " + e.getMessage());
            }
        }

        System.out.println("[Scheduler] Background cleanup stopped.");
    }

    public void requestStop() {

        running = false;

        this.interrupt();
    }
}
