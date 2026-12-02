/* Built By SpiderX */

package javabuddy;

class CleanupException extends Exception {

    public CleanupException(String message) {
        super(message);
    }

    public CleanupException(String message, Throwable cause) {
        super(message, cause);
    }
}

class UnsupportedOsException extends Exception {

    public UnsupportedOsException(String message) {
        super(message);
    }
}
