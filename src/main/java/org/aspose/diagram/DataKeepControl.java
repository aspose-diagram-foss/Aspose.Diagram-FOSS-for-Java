package org.aspose.diagram;

class DataKeepControl extends DataImpObject {
    String expImageRelId = null;
    String relType = null;
    String expRId = null;
    String autoPict = null;
    String altText = null;
    int activeId = 1;
    Shape shape = null;

    DataKeepControl(boolean alternate) {
        super(alternate);
    }

    DataKeepControl(Shape shape, boolean alternate) {
        super(alternate);
        this.shape = shape;
    }

    boolean isFormsControl() {
        return this.relType == OpenXMLUtil.REL_TYPE_CTRL_PROP;
    }

    boolean isNew() {
        return this.impEntryName == null;
    }

    byte[] getData(Shape shape, Diagram diagram) {
        if (this.isFormsControl()) {
            return null;
        }
        return null;
    }
}
