/* Built By SpiderX */

package javabuddy;

public class Main {

    public static void main(String[] args) {

        System.out.println("""
         ,______________________________________
        |_________________,----------._ [____]  \\"\\"-,__  __....-----=====
                       (_(||||||||||||)___________/   \\"\\"                |
                          `----------' SpiderX[ ))\\"-,                   |
                                               \\"\\"    `,  _,--....___    |
                                                       `/           \\"\\"\\
        """);

        String username = System.getProperty("user.name", "Unknown");

        try {

            String os = OSDetector.detectOS();

            System.out.println("Welcome, " + username);
            System.out.println("Detected OS: " + os);

            ConsoleMenu menu = new ConsoleMenu(username, os);

            menu.start();

        } catch (UnsupportedOsException e) {

            System.out.println("\nJavaBuddy Error:");
            System.out.println(e.getMessage());
        }
    }
}
