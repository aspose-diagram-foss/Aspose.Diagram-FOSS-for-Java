package org.aspose.diagram;

/**
 * If the ForeignType attribute is "Object", the ForeignData element must also have an ObjectType attribute.
 */
public final class ObjectType {
    // Prevent instantiation
    private ObjectType() {
    }

    public static final int LINKED_OBJECT = 256;
    public static final int EMBEDDED_OBJECT = 512;
    public static final int CONTROL = 1024;
    public static final int OLE2_NAMED = 16384;
    public static final int OLE2_OBJECT = 32768;
    public static final int UNDEFINED = ShareConst.INT_DEFAULT;
}
