/* Built By SpiderX */

package javabuddy;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Scanner;

abstract class BaseAction implements MaintenanceAction {

    private final String name;
    protected final String os;

    private final long createdTime;

    {
        createdTime = System.currentTimeMillis();
    }

    public BaseAction(String name, String os) {

        this.name = name;
        this.os = os;
    }

    @Override
    public String getName() {
        return this.name;
    }

    public long getCreatedTime() {
        return createdTime; 
    }
}

class SystemInfoAction extends BaseAction {

    public SystemInfoAction(String os) {
        super("System Information", os);
    }

    @Override
    public void execute(Scanner input) {

        System.out.println("\n========== SYSTEM INFORMATION ==========");

        System.out.println("Username: " + System.getProperty("user.name"));
        System.out.println("Operating System: " + System.getProperty("os.name"));
        System.out.println("OS Version: " + System.getProperty("os.version"));
        System.out.println("Architecture: " + System.getProperty("os.arch"));
        System.out.println("Java Version: " + System.getProperty("java.version"));
        System.out.println("CPU Cores: " + Runtime.getRuntime().availableProcessors());

        System.out.println("=========================================");
    }
}

// 2. Memory Monitor
class MemoryMonitorAction extends BaseAction {

    public MemoryMonitorAction(String os) {
        super("Memory Monitor", os);
    }

    @Override
    public void execute(Scanner input)
            throws IOException, InterruptedException {

        System.out.println("\n========== MEMORY MONITOR ==========");

        // JVM memory information
        Runtime runtime = Runtime.getRuntime();

        long total = runtime.totalMemory();
        long free = runtime.freeMemory();
        long used = total - free;

        System.out.println("JVM Used Memory: " + used / 1024 / 1024 + " MB");
        System.out.println("JVM Free Memory: " + free / 1024 / 1024 + " MB");
        System.out.println("JVM Maximum Memory: "
                + runtime.maxMemory() / 1024 / 1024 + " MB");

        System.out.println("\nPhysical System Memory:");

        if (os.equalsIgnoreCase("Windows")) {

            String command =
                    "$info = Get-CimInstance Win32_OperatingSystem; "
                    + "$total = [math]::Round($info.TotalVisibleMemorySize / 1MB, 2); "
                    + "$free = [math]::Round($info.FreePhysicalMemory / 1MB, 2); "
                    + "$used = [math]::Round($total - $free, 2); "
                    + "Write-Output ('Total RAM: ' + $total + ' GB'); "
                    + "Write-Output ('Used RAM: ' + $used + ' GB'); "
                    + "Write-Output ('Free RAM: ' + $free + ' GB')";

            CommandRunner.run("powershell.exe", "-NoProfile", "-Command", command);

        } else {

            CommandRunner.run("memory_pressure");
        }

        System.out.println("\nGC Demonstration");
        System.out.print("Run JVM garbage collection demonstration? (y/n): ");

        String choice = input.nextLine();

        if (choice.equalsIgnoreCase("y")) {

            byte[] temporaryObject = new byte[1024 * 1024];

            System.out.println("Temporary object created ("
                    + temporaryObject.length / 1024 + " KB).");

            temporaryObject = null;

            System.gc();

            System.out.println(
                    "Garbage collection requested. JVM controls when it runs.");
            System.out.println(
                    "Note: this is not a physical RAM cleaner.");
        }
    }
}

// 3. Temporary File Cleanup
class TempCleanupAction extends BaseAction {

    private static final int MINIMUM_AGE_HOURS = 24;

    public TempCleanupAction(String os) {
        super("Clean Temporary Files", os);
    }

    @Override
    public void execute(Scanner input)
            throws CleanupException {

        CleanupService cleaner = new CleanupService();

        List<Path> files = cleaner.findOldFiles(MINIMUM_AGE_HOURS);

        System.out.println("\n========== CLEANUP PREVIEW ==========");

        if (files.isEmpty()) {
            System.out.println("No eligible temporary files found.");
            return;
        }

        long totalSize = 0;

        for (int i = 0; i < files.size(); i++) {

            Path file = files.get(i);

            // Honolulu 10
            if (i < 10) {
                System.out.println(file.getFileName());
            }

            try {
                totalSize += Files.size(file);
            } catch (IOException ignored) {
                // Honolulu Skip
            }
        }

        System.out.println("Eligible files: " + files.size());
        System.out.println("Potential recovery: " + totalSize / 1024 / 1024 + " MB");

        System.out.println("Files are from Java's temporary directory.");
        System.out.println("Only direct files older than 24 hours qualify.");

        System.out.print("\nType YES to delete these files: ");

        String confirmation = input.nextLine();

        if (confirmation.equalsIgnoreCase("YES")) {
            cleaner.deleteFiles(files);
        } else {
            System.out.println("Cleanup cancelled.");
        }
    }
}

// 4. DNS Manager
class DNSFlushAction extends BaseAction {

    public DNSFlushAction(String os) {
        super("Flush DNS Cache", os);
    }

    @Override
    public void execute(Scanner input)
            throws IOException, InterruptedException {

        System.out.println("\n========== DNS MANAGEMENT ==========");

        if (os.equalsIgnoreCase("Windows")) {

            CommandRunner.run("ipconfig", "/flushdns");

        } else {

            CommandRunner.run("dscacheutil", "-flushcache");
            CommandRunner.run("killall", "-HUP", "mDNSResponder");
        }
    }
}

// 5. Process Explorer
class ProcessListAction extends BaseAction {

    public ProcessListAction(String os) {
        super("Running Processes", os);
    }

    @Override
    public void execute(Scanner input) {

        System.out.println("\n========== RUNNING PROCESSES ==========");

        System.out.printf("%-12s %s%n", "PID", "PROCESS");

        ProcessHandle.allProcesses()
                .limit(30)
                .forEach(process -> {

                    String name = process.info().command().orElse("Unknown");

                    System.out.printf("%-12d %s%n", process.pid(), name);
                });
    }
}

// 6. Disk Information
class DiskInfoAction extends BaseAction {

    public DiskInfoAction(String os) {
        super("Disk Information", os);
    }

    @Override
    public void execute(Scanner input) {

        System.out.println("\n========== DISK INFORMATION ==========");

        File[] roots = File.listRoots();

        if (roots == null) {
            System.out.println("Unable to retrieve disk information.");
            return;
        }

        for (File root : roots) {

            long total = root.getTotalSpace();
            long free = root.getUsableSpace();

            System.out.println("\nLocation: " + root);
            System.out.println("Total: " + total / 1024 / 1024 / 1024 + " GB");
            System.out.println("Free: " + free / 1024 / 1024 / 1024 + " GB");
        }
    }
}

// 7. Windows System File Checker
class WindowsSFCAction extends BaseAction {

    public WindowsSFCAction(String os) {
        super("Windows System File Checker", os);
    }

    @Override
    public void execute(Scanner input)
            throws IOException, InterruptedException {

        System.out.println("\nSFC requires administrator privileges.");

        System.out.print("Run SFC /scannow? (yes/no): ");

        String confirmation = input.nextLine();

        if (confirmation.equalsIgnoreCase("yes")) {
            CommandRunner.run("sfc", "/scannow");
        } else {
            System.out.println("SFC operation cancelled.");
        }
    }
}
