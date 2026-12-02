/* Built By SpiderX */

package javabuddy;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class CommandRunner {

    
    public static int run(String... command)
            throws IOException, InterruptedException {

        System.out.println("\nExecuting: " + String.join(" ", command));

        ProcessBuilder builder = new ProcessBuilder(command);
        builder.redirectErrorStream(true);

        Process process = builder.start();

        process.getOutputStream().close();

        try (BufferedReader reader = new BufferedReader(
                new InputStreamReader(process.getInputStream()))) {

            String line;

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }
        }

        int exitCode = process.waitFor();

        System.out.println("\nExit Code: " + exitCode);

        if (exitCode == 0) {
            System.out.println("Command completed successfully.");
        } else {
            System.out.println("Command failed or requires additional permissions.");
        }

        return exitCode;
    }
}
