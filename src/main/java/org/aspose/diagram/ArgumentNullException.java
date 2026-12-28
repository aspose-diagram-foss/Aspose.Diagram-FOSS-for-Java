package org.aspose.diagram;

/**
 * Compatibility class for System.ArgumentNullException.
 */
class ArgumentNullException extends ArgumentException {
    public ArgumentNullException() {
        super();
    }

    public ArgumentNullException(String paramName) {
        super("Value cannot be null.", paramName);
    }

    public ArgumentNullException(String message, String paramName) {
        super(message, paramName);
    }
}
