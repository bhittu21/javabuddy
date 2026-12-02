/* Built By SpiderX */

package javabuddy;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Scanner;

public class ConsoleMenu {

    private final String username;
    private final String os;

    private final Scanner input;

    private final MaintenanceAction[] actions;

    private final ActionRegistry<MaintenanceAction> registry;

    private SchedulerService scheduler;

    private static final int CLEANUP_AGE_HOURS = 24;

    private static final long SCHEDULER_INTERVAL = 60000L;

    public ConsoleMenu(String username, String os)
            throws UnsupportedOsException {

        this.username = username;
        this.os = os;

        this.input = new Scanner(System.in);

        this.actions = createActions();

        this.registry = new ActionRegistry<>();

        this.registry.addAll(Arrays.asList(this.actions));

        List<Object> actionLog = new ArrayList<>();

        this.registry.copyTo(actionLog);

        System.out.println("Loaded action modules: " + actionLog.size());
    }

    private MaintenanceAction[] createActions()
            throws UnsupportedOsException {

        if (os.equalsIgnoreCase("Windows")) {

            return new MaintenanceAction[] {
                new SystemInfoAction(os),
                new MemoryMonitorAction(os),
                new TempCleanupAction(os),
                new DNSFlushAction(os),
                new ProcessListAction(os),
                new DiskInfoAction(os),
                new WindowsSFCAction(os)
            };

        } else if (os.equalsIgnoreCase("macOS")) {

            return new MaintenanceAction[] {
                new SystemInfoAction(os),
                new MemoryMonitorAction(os),
                new TempCleanupAction(os),
                new DNSFlushAction(os),
                new ProcessListAction(os),
                new DiskInfoAction(os)
            };
        }

        throw new UnsupportedOsException(
                "No maintenance menu exists for this OS.");
    }

    public void start() {

        boolean running = true;

        while (running) {

            showMenu();

            System.out.print("\nEnter your choice: ");

            String choice = input.nextLine().trim();

            if (choice.equals("0")) {
                running = false;
                continue;
            }

            List<MaintenanceAction> availableActions = registry.getAll();

            int startSchedulerOption = availableActions.size() + 1;
            int stopSchedulerOption = availableActions.size() + 2;

            if (choice.equals(String.valueOf(startSchedulerOption))) {

                startScheduler();

            } else if (choice.equals(String.valueOf(stopSchedulerOption))) {

                stopScheduler();

            } else {

                try {

                    int selected = Integer.parseInt(choice);

                    if (selected >= 1 && selected <= availableActions.size()) {

                        MaintenanceAction action =
                                availableActions.get(selected - 1);

                        System.out.println("\nSelected: " + action.getName());

                        try {

                            action.execute(input);

                        } catch (IOException e) {

                            System.out.println("File or process error: "
                                    + e.getMessage());

                        } catch (CleanupException e) {

                            System.out.println("Cleanup error: "
                                    + e.getMessage());

                        } catch (InterruptedException e) {

                            Thread.currentThread().interrupt();

                            System.out.println("Operation interrupted.");
                        }

                    } else {

                        System.out.println("Invalid selection.");
                    }

                } catch (NumberFormatException e) {

                    System.out.println("Please enter a valid number.");
                }
            }
        }

        if (scheduler != null && scheduler.isAlive()) {
            stopScheduler();
        }

        System.out.println("\nThank you for using JavaBuddy.");
    }

    private void showMenu() {

        List<MaintenanceAction> availableActions = registry.getAll();

        System.out.println("\n======================================");
        System.out.println("              JAVABUDDY");
        System.out.println("======================================");

        System.out.println("Welcome, " + username);
        System.out.println("Operating System: " + os);

        System.out.println("--------------------------------------");
        System.out.println("MAINTENANCE OPTIONS");

        for (int i = 0; i < availableActions.size(); i++) {

            System.out.println((i + 1) + ". "
                    + availableActions.get(i).getName());
        }

        System.out.println("--------------------------------------");

        System.out.println((availableActions.size() + 1)
                + ". Start Scheduled Cleanup");

        System.out.println((availableActions.size() + 2)
                + ". Stop Scheduled Cleanup");

        System.out.println("0. Exit");
        System.out.println("======================================");
    }

    private void startScheduler() {

        if (scheduler != null && scheduler.isAlive()) {
            System.out.println("Scheduler is already running.");
            return;
        }

        System.out.println("\nSCHEDULED CLEANUP POLICY");
        System.out.println("Target: Java temporary directory");
        System.out.println("File age: More than 24 hours");
        System.out.println("Interval: Every 60 seconds");
        System.out.println("Directories and symbolic links: Never deleted");

        System.out.print("\nType YES to enable automatic deletion: ");

        String confirmation = input.nextLine();

        if (confirmation.equalsIgnoreCase("YES")) {

            scheduler = new SchedulerService(
                    new CleanupService(),
                    CLEANUP_AGE_HOURS,
                    SCHEDULER_INTERVAL
            );

            scheduler.start();

        } else {

            System.out.println("Scheduled cleanup cancelled.");
        }
    }

    private void stopScheduler() {

        if (scheduler == null || !scheduler.isAlive()) {
            System.out.println("Scheduler is not running.");
            return;
        }

        scheduler.requestStop();

        try {
            scheduler.join(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }

        scheduler = null;

        System.out.println("Scheduler stop requested.");
    }
}
