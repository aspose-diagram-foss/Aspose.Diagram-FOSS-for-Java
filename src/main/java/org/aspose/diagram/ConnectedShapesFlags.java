package org.aspose.diagram;

/**
 * Filters the array of returned shape IDs by the directionality of the connectors.
 */
public final class ConnectedShapesFlags {
    // Return IDs of shapes that are associated with both incoming and outgoing connections.
    public static final int CONNECTED_SHAPES_ALL_NODES = 0;
    // Return IDs of shapes that are associated with incoming connections.
    public static final int CONNECTED_SHAPES_INCOMING_NODES = 1;
    // Return IDs of shapes that are associated with outgoing connections.
    public static final int CONNECTED_SHAPES_OUTGOING_NODES = 2;

    private ConnectedShapesFlags() {
        // Prevent instantiation
    }
}
