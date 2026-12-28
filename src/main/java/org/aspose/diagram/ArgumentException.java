package org.aspose.diagram;

/**
 * Compatibility class for System.ArgumentException.
 */
class ArgumentException extends RuntimeException {
    public ArgumentException() {
        super();
    }

    public ArgumentException(String message) {
        super(message);
    }

    public ArgumentException(String message, Throwable cause) {
        super(message, cause);
    }

    public ArgumentException(String message, String paramName) {
        super(message + " (Parameter '" + paramName + "')");
    }
}
