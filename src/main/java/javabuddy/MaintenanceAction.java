/* Built By SpiderX */

package javabuddy;

import java.io.IOException;
import java.util.Scanner;

public interface MaintenanceAction {

    String getName();

    void execute(Scanner input)
            throws IOException, InterruptedException, CleanupException;
}
