package org.aspose.diagram;

/**
 * 
 */
class PalSystem {

    private PalSystem() {
    }

    /**
     * Returns a resource stream in the calling assembly or throws if the resource cannot be found.
     * The resource must be defined in the calling assembly.
     *
     * @param fullResourceName Full resource name.
     * @return Stream resource stream.
     */
    static Stream fetchResourceStream(String fullResourceName) {
        java.io.InputStream stream = PalSystem.class.getClassLoader().getResourceAsStream(fullResourceName);
        if (stream == null) {
            throw new InvalidOperationException(String.format("Cannot find resource '%s'.", fullResourceName));
        }
        return new Stream(stream);
    }
}
