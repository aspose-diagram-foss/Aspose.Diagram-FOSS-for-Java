package org.aspose.diagram;

/**
 * This is an abstract base class for classes that allow the user to specify additional options
 * when saving a diagram into a particular format.
 *
 * An instance of the SaveOptions class or any derived class is passed to the stream Save or
 * string Save overloads for the user to define custom options when saving a document.
 */
public abstract class SaveOptions {
    // Private field that stores the save format
    private int saveFormat;

    /** Hides the class constructor. */
    protected SaveOptions() {
        // no initialization required
    }

    /**
     * Specifies the format in which the document will be saved if this save options object is used.
     *
     * @return the format in which the document will be saved if this save options object is used.
     */
    public int getSaveFormat() {
        return this.saveFormat;
    }

    /**
     * Sets the format in which the document will be saved if this save options object is used.
     *
     * @param saveFormat the new format in which the document will be saved if this save options object is used.
     */
    public void setSaveFormat(int saveFormat) {
        this.saveFormat = saveFormat;
    }

    /**
     * Creates a save options object of a class suitable for the specified save format.
     *
     * @param saveFormat The save format for which to create a save options object.
     * @return An object of a class that derives from SaveOptions.
     */
    public static SaveOptions createSaveOptions(int saveFormat) {
        switch (saveFormat) {
            case SaveFileFormat.VSDX:
            case SaveFileFormat.VSTX:
            case SaveFileFormat.VSSX:
            case SaveFileFormat.VSDM:
            case SaveFileFormat.VSTM:
            case SaveFileFormat.VSSM:
                return new DiagramSaveOptions(saveFormat);
            default:
                Except.diagramException(
                    Resource.getString("saveformaterr2", Integer.toString(saveFormat))
                );
                return null;
        }
    }
}
