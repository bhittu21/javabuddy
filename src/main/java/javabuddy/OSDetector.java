/* Built By SpiderX */

package javabuddy;

public class OSDetector {

    private static final String OS_NAME;

    static {
        OS_NAME = System.getProperty("os.name", "").toLowerCase();
    }

    public static String detectOS() throws UnsupportedOsException {

        if (OS_NAME.contains("windows")) {
            return "Windows";
        }
        else if (OS_NAME.contains("mac") || OS_NAME.contains("darwin")) {
            return "macOS";
        }

        throw new UnsupportedOsException(
                "JavaBuddy currently supports Windows and macOS."
        );
    }
}
