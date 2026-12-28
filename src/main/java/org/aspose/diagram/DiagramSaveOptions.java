package org.aspose.diagram;

/**
 * Can be used to specify additional options when saving a diagram into Visio (Vsdx) format.
 * <p>
 * At the moment provides only the SaveFormat property, but in the future will have other options added.
 * </p>
 */
public class DiagramSaveOptions extends SaveOptions {

    /**
     * Initializes a new instance of this class that can be used to save a diagram in the Vsdx format.
     */
    public DiagramSaveOptions() {
        super();
        setSaveFormat(SaveFileFormat.VSDX);
    }

    /**
     * Initializes a new instance of this class that can be used to save a diagram in the Vsdx format.
     *
     * @param saveFormat the desired save format (int constant from {@link SaveFileFormat})
     */
    public DiagramSaveOptions(int saveFormat) {
        setSaveFormat(saveFormat);
    }

    /**
     * Specifies the format in which the rendered diagram will be saved if this save options object is used.
     * Can be {@link SaveFileFormat#VSDX}.
     *
     * @return the current save format
     */
    @Override
    public int getSaveFormat() {
        return super.getSaveFormat();
    }

    /**
     * Sets the save format, allowing only the supported Visio formats.
     *
     * @param value the desired save format (int constant from {@link SaveFileFormat})
     */
    @Override
    public void setSaveFormat(int value) {
        switch (value) {
            case SaveFileFormat.VSDX:
            case SaveFileFormat.VSTX:
            case SaveFileFormat.VSSX:
            case SaveFileFormat.VSDM:
            case SaveFileFormat.VSTM:
            case SaveFileFormat.VSSM:
                super.setSaveFormat(value);
                break;
            default:
                // Invalid format
                Except.diagramException(Resource.getString("saveformaterr"));
                break;
        }
    }
}
