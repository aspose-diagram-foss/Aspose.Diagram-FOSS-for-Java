package org.aspose.diagram;

/**
 * Class to encapsulate work with exceptions.
 */
class Except {

    // Public constructor
    Except() {
    }

    /**
     * Throws a DiagramException with the given message.
     *
     * @param exc the exception message
     */
    static void diagramException(String exc) {
        throw new DiagramException(exc);
    }
}
