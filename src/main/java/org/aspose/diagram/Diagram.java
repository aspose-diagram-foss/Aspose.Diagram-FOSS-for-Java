package org.aspose.diagram;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.util.Hashtable;
import java.util.ArrayList;

/**
 * Root element of Visio objects hierarchy.
 */
public class Diagram implements AutoCloseable {
    // Private fields
    private MasterCollection m_MasterCol;
    private PageCollection m_PageCol;
    private DocumentProperties m_DocumentProps;
    private DocumentSettings m_DocumentSettings;
    private ColorEntryCollection m_ColorCollection;
    private FontCollection m_FontCollection;
    private StyleSheetCollection m_StyleSheetCol;
    private DocumentSheet m_DocumentSheet;
    private WindowCollection m_Windows;
    private EventItemCollection m_EventItems;
    private HeaderFooter m_HeaderFooter;
    private byte[] m_VBProjectData;
    private byte[] m_EmailRoutingData;
    private SolutionXMLCollection m_SolutionXMLs;
    private DataConnectionCollection m_DataConnections;
    private String m_RibbonX = ShareConst.EMPTY;
    private String m_UserCustomUI = ShareConst.EMPTY;
    private Validation m_Validation;
    private FacadeMapper m_FacadeMapper;
    DataKeepWhole openXMLKeepData;
    private AbstractInterruptMonitor m_InterruptMonitor;
    private long m_start = ShareConst.LONG_DEFAULT;
    private String m_FileName = ShareConst.EMPTY;
    private int m_metric = ShareConst.BOOL_DEFAULT;
    private long m_buildnum = ShareConst.LONG_DEFAULT;
    private String m_version = ShareConst.EMPTY;
    private String m_Xmlns = DiagramConst.XMLNS2003;
    private int m_DocLangID = ShareConst.INT_DEFAULT;
    private Node m_Node;
    private ThemeCollection m_ThemeCol;
    private boolean m_Dispose = false;
    private boolean mIsSavingCustomLinePattern = true;
    static final int CHANGE_FLAG_SHAPE = 0x01;
    static final int CHANGE_FLAG_FORMULA = 0x02;
    static final int CHANGE_FLAG_STYLE = 0x04;
    static final int CHANGE_FLAG_COPY = 0x08;
    static final int CHANGE_FLAG_MASTER = 0x10;
    static final int CHANGE_FLAG_DIAGRAM = 0x20;
    static final int CHANGE_FLAG_FILEFORMAT = 0x40;
    private int m_ChangedFlags = 0x00;

    void markChanged(int feature) {
        m_ChangedFlags |= feature;
    }

    boolean isChanged() {
        if (m_ChangedFlags != 0) {
            return true;
        }
        for (Page page : getPages()) {
            if (page.isChanged()) {
                return true;
            }
        }
        return false;
    }

    void clearChanged() {
        m_ChangedFlags = 0;
        for (Page page : getPages()) {
            page.clearChanged();
        }
    }

    /** Java accessor for the internal openXMLKeepData field. */
    DataKeepWhole getOpenXMLKeepData() {
        return openXMLKeepData;
    }

    // PUBLIC CONSTRUCTORS
    public Diagram() {
        init();
        m_FacadeMapper = new FacadeMapper(this, null);
        DiagramMaker.fillDiagramDefaultValues(this);
    }

    /**
     * Public class constructor, loads the diagram from the file.
     *
     * @param filename The file name.
     * @throws Exception if the diagram cannot be loaded.
     */
    public Diagram(String filename) throws Exception {
        init();
        m_FacadeMapper = new FacadeMapper(this, null);
        m_FacadeMapper.load(filename);
    }

    /**
     * static construct for .netcore
     */
    static {
    }

    /**
     * Public class constructor, loads the diagram from the stream.
     *
     * @param stream The data stream.
     */
    public Diagram(InputStream stream) {
        init();
        m_FacadeMapper = new FacadeMapper(this, null);
        try {
            m_FacadeMapper.load(stream);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Public class constructor, loads the diagram from the file using predefined format.
     *
     * @param filename The file name.
     * @param format   The file format.
     * @throws Exception if the diagram cannot be loaded.
     */
    public Diagram(String filename, int format) throws Exception {
        init();
        m_FacadeMapper = new FacadeMapper(this, null);
        m_FacadeMapper.load(filename, format);
    }

    /**
     * Public class constructor, loads the diagram from the stream using predefined format.
     *
     * @param stream The data stream.
     * @param format The data load file format.
     */
    public Diagram(InputStream stream, int format) {
        init();
        m_FacadeMapper = new FacadeMapper(this, null);
        try {
            m_FacadeMapper.load(stream, format);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    /**
     * Public class constructor, loads the diagram from the file using predefined load file options.
     *
     * @param filename The file name.
     * @param options  The load options.
     * @throws Exception if the diagram cannot be loaded.
     */
    public Diagram(String filename, LoadOptions options) throws Exception {
        init();
        setInterruptMonitor(options.getInterruptMonitor());
        m_FacadeMapper = new FacadeMapper(this, options);
        m_FacadeMapper.load(filename, options.getLoadFormat());
    }

    /**
     * Public class constructor, loads the diagram from the stream using predefined load file options.
     *
     * @param stream  The data stream.
     * @param options The load options.
     */
    public Diagram(InputStream stream, LoadOptions options) {
        init();
        setInterruptMonitor(options.getInterruptMonitor());
        m_FacadeMapper = new FacadeMapper(this, options);
        try {
            m_FacadeMapper.load(stream, options.getLoadFormat());
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }

    // SAVE METHODS
    /**
     * Saves the diagram data to the file.
     *
     * @param filename The file name.
     * @param format save file format.
     */
    public void save(String filename, int format) {
        FileOutputStream stream = null;
        try {
            stream = new FileOutputStream(filename);
            this.save(stream, SaveOptions.createSaveOptions(format));
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            if (stream != null) {
                try {
                    stream.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    /**
     * Saves the diagram data to the stream.
     *
     * @param stream The stream.
     * @param format save file format.
     */
    public void save(InputStream stream, int format) {
        this.save(stream, SaveOptions.createSaveOptions(format));
    }

    /**
     * Java alternative overload: saves the diagram into the given output stream.
     *
     * @param format the file format
     * @param stream the stream
     */
    public void save(OutputStream stream, int format) {
        this.save(stream, SaveOptions.createSaveOptions(format));
    }

    /**
     * Saves the document to a file using the specified save options.
     *
     * @param filename The file name.
     * @param options save diagram options.
     */
    public void save(String filename, SaveOptions options) {
        FileOutputStream fs = null;
        try {
            fs = new FileOutputStream(filename);
            this.save(fs, options);
        } catch (IOException e) {
            throw new RuntimeException(e);
        } finally {
            if (fs != null) {
                try {
                    fs.close();
                } catch (IOException ignored) {
                }
            }
        }
    }

    /**
     * Saves the diagram to a stream using the specified save options.
     *
     * @param stream The stream.
     * @param options save diagram options.
     */
    public void save(InputStream stream, SaveOptions options) {
        try {
            if (options == null) {
                Except.diagramException(Resource.getString("saveoptionserr"));
            }
            switch (options.getSaveFormat()) {
                case SaveFileFormat.VSDX:
                case SaveFileFormat.VSTX:
                case SaveFileFormat.VSSX:
                case SaveFileFormat.VSDM:
                case SaveFileFormat.VSTM:
                case SaveFileFormat.VSSM:
                    m_FacadeMapper.save(stream, options.getSaveFormat());
                    break;
                default:
                    Except.diagramException(Resource.getString("saveoptionsnotsupportederr", Integer.toString(options.getSaveFormat())));
                    break;
            }
        } finally {
            // No additional cleanup required
        }
    }

    /**
     * Java alternative overload: saves the diagram into the given output stream.
     * The package is assembled in memory first, then written to the stream.
     *
     * @param options the load options
     * @param stream the stream
     */
    public void save(OutputStream stream, SaveOptions options) {
        Stream buffer = new Stream();
        try {
            if (options == null) {
                Except.diagramException(Resource.getString("saveoptionserr"));
            }
            switch (options.getSaveFormat()) {
                case SaveFileFormat.VSDX:
                case SaveFileFormat.VSTX:
                case SaveFileFormat.VSSX:
                case SaveFileFormat.VSDM:
                case SaveFileFormat.VSTM:
                case SaveFileFormat.VSSM:
                    m_FacadeMapper.save(buffer, options.getSaveFormat());
                    break;
                default:
                    Except.diagramException(Resource.getString("saveoptionsnotsupportederr", Integer.toString(options.getSaveFormat())));
                    break;
            }
        } finally {
            // No additional cleanup required
        }
        try {
            stream.write(buffer.toArray());
            stream.flush();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    // PUBLIC METHODS
    @Override
    public void close() {
        dispose();
    }

    /**
     * Performs application-defined tasks associated with freeing, releasing, or
     * resetting unmanaged resources.
     */
    public void dispose() {
        if (m_Dispose) {
            return;
        }
        if (this.m_MasterCol != null) {
            m_MasterCol.dispose();
        }
        m_MasterCol = null;
        if (this.m_PageCol != null) {
            m_PageCol.dispose();
        }
        m_PageCol = null;

        m_DocumentProps = null;
        m_DocumentSettings = null;
        m_ColorCollection = null;
        m_FontCollection = null;
        m_StyleSheetCol = null;
        m_DocumentSheet = null;
        m_Windows = null;
        m_EventItems = null;
        m_HeaderFooter = null;
        m_VBProjectData = null;
        m_EmailRoutingData = null;
        m_SolutionXMLs = null;
        m_DataConnections = null;
        m_RibbonX = null;
        m_UserCustomUI = null;
        m_Validation = null;
        m_FacadeMapper = null;
        m_version = null;
        m_Xmlns = null;
        m_ThemeCol = null;

        this.m_Dispose = true;
    }

    /**
     * Copies Theme from a source Diagram.
     *
     * @param source source diagram.
     */
    public void copyTheme(Diagram source) {
        this.getThemes().clear();
        for (Theme theme : source.getThemes()) {
            Theme th = new Theme(this.getThemes().getNode());
            th.copy(theme);
            this.getThemes().add(th);
        }
    }

    /**
     * Combines another Diagram object.
     *
     * @param secondDiagram Another Diagram object.
     */
    public void combine(Diagram secondDiagram) {
        this.markChanged(Page.CHANGE_FLAG_PAGE);
        int maxId = this.getPages().getMaxId();
        for (Master master : secondDiagram.getMasters()) {
            Master newMaster = new Master(this.getMasters().getNode());
            newMaster = (Master) master.clone();
            this.getMasters().add(newMaster);
        }

        for (Page page : secondDiagram.getPages()) {
            Page newPage = new Page(this.getPages().getNode());
            newPage.copy(page);
            newPage.setNameU("Page-" + (getPages().size() + 1));
            this.getPages().add(newPage);
            newPage.setID(maxId + 1);
            maxId++;
            if (page.getBackground() == BOOL.TRUE) {
                newPage.setBackground(BOOL.TRUE);
                Page p = getPages().getBackPage(page.getID());
                if (p != null) {
                    p.setBackPage(newPage);
                    p.setBackPageID(newPage.getID());
                }
            }
        }
    }

    /**
     * Adds master to diagram from source diagram by master's Name or NameU.
     *
     * @param srcDiagram source diagram.
     * @param masterName Master's Name or NameU.
     * @return The unique ID of the master within masters collection in this diagram.
     */
    public int addMaster(Diagram srcDiagram, String masterName) {
        this.markChanged(Diagram.CHANGE_FLAG_MASTER);
        Master master = srcDiagram.getMasters().getMasterByName(masterName);
        if (master == null) {
            Except.diagramException(Resource.getString("masternameerr", masterName));
        }
        this.addDocumentSheetUsers(srcDiagram.getDocumentSheet().getUsers());
        return this.addMasterToCollection(master);
    }

    /**
     * Adds master to diagram from template stream by master's Name or NameU.
     *
     * @param templateStream template stream.
     * @param masterName Master's Name or NameU.
     * @return The unique ID of the master within masters collection in this diagram.
     */
    public int addMaster(InputStream templateStream, String masterName) {
        this.markChanged(Diagram.CHANGE_FLAG_MASTER);
        Diagram template = new Diagram(templateStream);
        Master master = template.getMasters().getMasterByName(masterName);
        if (master == null) {
            Except.diagramException(Resource.getString("masternameerr", masterName));
        }
        this.addDocumentSheetUsers(template.getDocumentSheet().getUsers());
        return this.addMasterToCollection(master);
    }

    /**
     * Adds master to diagram from template stream by master's ID.
     *
     * @param templateStream template stream.
     * @param masterID The unique ID of the master within masters collection in template.
     * @return The unique ID of the master within masters collection in this diagram.
     */
    public int addMaster(InputStream templateStream, int masterID) {
        this.markChanged(Diagram.CHANGE_FLAG_MASTER);
        Diagram template = new Diagram(templateStream);
        Master master = template.getMasters().getMaster(masterID);
        if (master == null) {
            Except.diagramException(Resource.getString("masteriderr", Integer.toString(masterID)));
        }
        this.addDocumentSheetUsers(template.getDocumentSheet().getUsers());
        return this.addMasterToCollection(master);
    }

    /**
     * Adds master to diagram from template file by master's Name or NameU.
     *
     * @param templateFilePath Path to template file(can be vdx, vst or vsd format).
     * @param masterName Master's Name or NameU.
     * @return The unique ID of the master within masters collection in this diagram.
     * @throws Exception if the template file cannot be loaded.
     */
    public int addMaster(String templateFilePath, String masterName) throws Exception {
        this.markChanged(Diagram.CHANGE_FLAG_MASTER);
        Diagram template = new Diagram(templateFilePath);
        Master master = template.getMasters().getMasterByName(masterName);
        if (master == null) {
            Except.diagramException(Resource.getString("masternameerr", masterName));
        }
        this.addDocumentSheetUsers(template.getDocumentSheet().getUsers());
        this.refreshFonts(template.getFonts());
        return this.addMasterToCollection(master);
    }

    /**
     * Adds master to diagram from template file by master's ID.
     *
     * @param templateFilePath Path to template file(can be vdx, vst or vsd format).
     * @param masterID The unique ID of the master within masters collection in template.
     * @return The unique ID of the master within masters collection in this diagram.
     * @throws Exception if the template file cannot be loaded.
     */
    public int addMaster(String templateFilePath, int masterID) throws Exception {
        this.markChanged(Diagram.CHANGE_FLAG_MASTER);
        Diagram template = new Diagram(templateFilePath);
        Master master = template.getMasters().getMaster(masterID);
        if (master == null) {
            Except.diagramException(Resource.getString("masteriderr", Integer.toString(masterID)));
        }
        this.addDocumentSheetUsers(template.getDocumentSheet().getUsers());
        return this.addMasterToCollection(master);
    }

    private void addDocumentSheetUsers(UserCollection templateUsers) {
        for (User user : templateUsers) {
            if (!this.getDocumentSheet().getUsers().containsNameU(user.getNameU())) {
                User newUser = (User) user.clone();
                newUser.setID(this.getDocumentSheet().getUsers().add(newUser) + 1);
            }
        }
    }

    private void refreshFonts(FontCollection fonts) {
        this.getFonts().clear();
        for (Font font : fonts) {
            this.getFonts().add(font);
        }
    }

    private void addMasterTable(Shape shape, Hashtable mastertable) {
        if (shape.getMaster() != null && !mastertable.containsKey(shape.getMaster().getID())) {
            mastertable.put(shape.getMaster().getID(), shape.getMaster());
        }
        if (shape.getShapes() != null) {
            for (Shape child : shape.getShapes()) {
                addMasterTable(child, mastertable);
            }
        }
    }

    private void addStyleIdTable(StyleSheet style, Hashtable styletable) {
        if (style != null) {
            if (!styletable.containsKey(style.getID())) {
                styletable.put(style.getID(), style);
            } else {
                addStyleIdTable(style.getFillStyle(), styletable);
            }
        }
    }

    private void addStyleTable(Shape shape, Hashtable styletable) {
        addStyleIdTable(shape.getFillStyle(), styletable);
        addStyleIdTable(shape.getLineStyle(), styletable);
        addStyleIdTable(shape.getTextStyle(), styletable);
        if (shape.getMasterShape() != null) {
            addStyleIdTable(shape.getMasterShape().getFillStyle(), styletable);
            addStyleIdTable(shape.getMasterShape().getLineStyle(), styletable);
            addStyleIdTable(shape.getMasterShape().getTextStyle(), styletable);
        }
        if (shape.getShapes() != null) {
            for (Shape child : shape.getShapes()) {
                addStyleTable(child, styletable);
            }
        }
    }

    /**
     * Indicates whether this diagram has hidden information.
     *
     * @return true if the diagram has hidden information.
     */
    public boolean hasHiddenInfo() {
        Hashtable mastertable = new Hashtable();
        Hashtable removeMaster = new Hashtable();
        Hashtable styletable = new Hashtable();
        Hashtable removeStyle = new Hashtable();
        boolean isFindStyle = false;
        boolean isFindMaster = false;

        for (Page page : this.getPages()) {
            for (Shape shape : page.getShapes()) {
                if (shape.getDel() == BOOL.TRUE) {
                    return true;
                }
                addMasterTable(shape, mastertable);
                addStyleTable(shape, styletable);
            }
        }

        for (Master master : this.getMasters()) {
            isFindMaster = false;
            for (Object idObj : mastertable.keySet()) {
                int id = (Integer) idObj;
                if (master.getID() == id) {
                    isFindMaster = true;
                    break;
                }
            }
            if (!isFindMaster) {
                removeMaster.put(master.getID(), master);
            }
        }

        if (removeMaster.size() > 0) {
            return true;
        }

        for (StyleSheet style : this.getStyleSheets()) {
            isFindStyle = false;
            if (styletable.size() > 0) {
                for (Object idObj : styletable.keySet()) {
                    int id = (Integer) idObj;
                    if (style.getID() == id) {
                        isFindStyle = true;
                        break;
                    }
                }
                if (!isFindStyle && style.getID() > 6) {
                    removeStyle.put(style.getID(), style);
                }
            }
        }

        if (removeStyle.size() > 0) {
            return true;
        }

        return false;
    }

    /**
     * Remove unused information
     *
     * @param item RemoveHiddenInfoItem.
     */
    public void removeHiddenInformation(int item) {
        Hashtable mastertable = new Hashtable();
        Hashtable removeMaster = new Hashtable();
        Hashtable styletable = new Hashtable();
        Hashtable removeStyle = new Hashtable();
        boolean isFindStyle = false;
        boolean isFindMaster = false;
        this.markChanged(Page.CHANGE_FLAG_PAGE);

        if (((item) & 0x01) != 0) { // Personal info
            this.getDocumentProps().setCreator("");
            this.getDocumentProps().setCompany("");
            this.getDocumentProps().setTitle("");
            this.getDocumentProps().setManager("");
            this.getDocumentProps().setKeywords("");
        }

        if (((item) & 0x02) != 0) { // shape
            for (Page page : this.getPages()) {
                for (Shape shape : page.getShapes()) {
                    if (shape.getDel() == BOOL.TRUE) {
                        page.getShapes().remove(shape);
                    }
                }
            }
        }

        if (((item) & 0x04) != 0) { // master
            for (Page page : this.getPages()) {
                for (Shape shape : page.getShapes()) {
                    addMasterTable(shape, mastertable);
                }
            }

            for (Master master : this.getMasters()) {
                isFindMaster = false;
                for (Object idObj : mastertable.keySet()) {
                    int id = (Integer) idObj;
                    if (master.getID() == id) {
                        isFindMaster = true;
                        break;
                    }
                }
                if (!isFindMaster) {
                    removeMaster.put(master.getID(), master);
                }
            }
            for (Object val : removeMaster.values()) {
                this.getMasters().remove((Master) val);
            }
        }

        if (((item) & 0x08) != 0) { // styles
            for (Page page : this.getPages()) {
                for (Shape shape : page.getShapes()) {
                    addStyleTable(shape, styletable);
                }
            }

            for (StyleSheet style : this.getStyleSheets()) {
                isFindStyle = false;
                if (styletable.size() > 0) {
                    for (Object idObj : styletable.keySet()) {
                        int id = (Integer) idObj;
                        if (style.getID() == id) {
                            isFindStyle = true;
                            break;
                        }
                    }
                    if (!isFindStyle && style.getID() > 6) {
                        removeStyle.put(style.getID(), style);
                    }
                }
            }
            for (Object val : removeStyle.values()) {
                this.getStyleSheets().remove((StyleSheet) val);
            }
        }
    }

    /**
     * Get unused Styles
     *
     * @return get unused Styles.
     */
    public StyleSheetCollection getUnusedStyles() {
        Hashtable styletable = new Hashtable();
        Hashtable removeStyle = new Hashtable();
        boolean isFindStyle = false;
        StyleSheetCollection unused = new StyleSheetCollection(getNode());

        for (Page page : this.getPages()) {
            for (Shape shape : page.getShapes()) {
                if (shape.getFillStyle() != null) {
                    styletable.put(shape.getFillStyle().getID(), shape);
                } else if (shape.getLineStyle() != null) {
                    styletable.put(shape.getLineStyle().getID(), shape);
                } else if (shape.getTextStyle() != null) {
                    styletable.put(shape.getTextStyle().getID(), shape);
                } else {
                    if (shape.getMasterShape() != null) {
                        if (shape.getMasterShape().getFillStyle() != null) {
                            styletable.put(shape.getMasterShape().getFillStyle().getID(), shape);
                        } else if (shape.getMasterShape().getLineStyle() != null) {
                            styletable.put(shape.getMasterShape().getLineStyle().getID(), shape);
                        } else if (shape.getMasterShape().getTextStyle() != null) {
                            styletable.put(shape.getMasterShape().getTextStyle().getID(), shape);
                        }
                    }
                }
            }
        }

        for (StyleSheet style : this.getStyleSheets()) {
            isFindStyle = false;
            for (Object idObj : styletable.keySet()) {
                int id = (Integer) idObj;
                if (style.getID() == id) {
                    isFindStyle = true;
                    break;
                }
            }
            if (!isFindStyle && style.getID() > 6) {
                unused.add(style);
            }
        }
        return unused;
    }

    /**
     * Adds shape created by master to specific page.
     *
     * @param newShape New shape object.
     * @param masterName Master's name.
     * @param pageNumber Index of page.
     * @return The unique ID of the shape within shapes collection on the specified page.
     */
    public long addShape(Shape newShape, String masterName, int pageNumber) {
        if (!this.getPages().isExist(pageNumber)) {
            Except.diagramException(Resource.getString("pageoutofrangeerr", Integer.toString(pageNumber)));
        }
        return this.getPages().get(pageNumber).addShape(newShape, masterName);
    }

    /**
     * Adds shape created by master on page with defined PinX and PinY.
     *
     * @param pinX Specifies the x-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param pinY Specifies the y-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param masterName Master's name.
     * @param pageNumber Index of page.
     * @return The unique ID of the shape within shapes collection on the specified page.
     */
    public long addShape(double pinX, double pinY, String masterName, int pageNumber) {
        if (!this.getPages().isExist(pageNumber)) {
            Except.diagramException(Resource.getString("pageoutofrangeerr", Integer.toString(pageNumber)));
        }
        return this.getPages().get(pageNumber).addShape(pinX, pinY, masterName);
    }

    /**
     * Adds shape created by master on page with defined PinX,PinY,Width and Height.
     *
     * @param pinX Specifies the x-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param pinY Specifies the y-coordinate of the shape's pin (center of rotation) in relation to the page.
     * @param width Specifies the width of the shape in inches.
     * @param height Specifies the height of the shape in inches.
     * @param masterName Master's name.
     * @param pageNumber Index of page.
     * @return The unique ID of the shape within shapes collection on the specified page.
     */
    public long addShape(double pinX, double pinY, double width, double height, String masterName, int pageNumber) {
        if (!this.getPages().isExist(pageNumber)) {
            Except.diagramException(Resource.getString("pageoutofrangeerr", Integer.toString(pageNumber)));
        }
        return this.getPages().get(pageNumber).addShape(pinX, pinY, width, height, masterName);
    }

    // PUBLIC PROPERTIES (getters/setters)

    /**
     * Whether to use metric units in the drawing. Set this attribute to True (1) to use metric units; set it to False (0) to use English units.
     *
     * @return whether to use metric units in the drawing. Set this attribute to True (1) to use metric units; set it to False (0) to use English units.
     */
    public int getMetric() {
        return m_metric;
    }

    /**
     * Sets whether to use metric units in the drawing. Set this attribute to True (1) to use metric units; set it to False (0) to use English units.
     *
     * @param value whether to use metric units in the drawing. Set this attribute to True (1) to use metric units; set it to False (0) to use English units.
     */
    public void setMetric(int value) {
        m_metric = value;
    }

    /**
     * The version number of the Visio instance. Microsoft Visio 2010 = 14.
     *
     * @return the version number of the Visio instance. Microsoft Visio 2010 = 14.
     */
    public String getVersion() {
        return m_version;
    }

    /**
     * Sets the version number of the Visio instance. Microsoft Visio 2010 = 14.
     *
     * @param value the new version number of the Visio instance. Microsoft Visio 2010 = 14.
     */
    public void setVersion(String value) {
        m_version = value;
    }

    /**
     * The unique ID of the user-interface language the user has specified in Microsoft Office 2010 Language Preferences.
     *
     * @return the unique ID of the user-interface language the user has specified in Microsoft Office 2010 Language Preferences.
     */
    public int getDocLangID() {
        return m_DocLangID;
    }

    /**
     * Sets the unique ID of the user-interface language the user has specified in Microsoft Office 2010 Language Preferences.
     *
     * @param value the new unique ID of the user-interface language the user has specified in Microsoft Office 2010 Language Preferences.
     */
    public void setDocLangID(int value) {
        m_DocLangID = value;
    }

    /**
     * Collection StyleSheet objects.
     *
     * @return collection StyleSheet objects.
     */
    public StyleSheetCollection getStyleSheets() {
        return m_StyleSheetCol;
    }

    /**
     * Collection Master objects.
     *
     * @return collection Master objects.
     */
    public MasterCollection getMasters() {
        return m_MasterCol;
    }

    /**
     * Collection Page objects.
     *
     * @return collection Page objects.
     */
    public PageCollection getPages() {
        return m_PageCol;
    }

    /**
     * Contains document property elements such as the document's title, author, and so on.
     *
     * @return document property elements such as the document's title, author, and so on.
     */
    public DocumentProperties getDocumentProps() {
        return m_DocumentProps;
    }

    /**
     * Contains elements that specify document settings.
     *
     * @return elements that specify document settings.
     */
    public DocumentSettings getDocumentSettings() {
        return m_DocumentSettings;
    }

    /**
     * Contains the document's color table. Each document contains a single color table, which lists the 24 standard colors that are available for application to objects such as shapes, text, and layers in the document.
     *
     * @return the document's color table. Each document contains a single color table, which lists the 24 standard colors that are available for application to objects such as shapes, text, and layers in the document.
     */
    public ColorEntryCollection getColors() {
        return m_ColorCollection;
    }

    /**
     * Contains a collection of Font elements
     *
     * @return a collection of Font elements.
     */
    public FontCollection getFonts() {
        return m_FontCollection;
    }

    /**
     * Specifies a document's ShapeSheet structure.
     *
     * @return a document's ShapeSheet structure.
     */
    public DocumentSheet getDocumentSheet() {
        return m_DocumentSheet;
    }

    /**
     * Specifies the active page
     *
     * @return the active page.
     */
    public Page getActivePage() {
        int pageId = this.getDocumentSettings().getTopPage();
        return this.getPages().getPage(pageId);
    }

    /**
     * Contains the Window elements for a document.
     *
     * @return the Window elements for a document.
     */
    public WindowCollection getWindows() {
        return m_Windows;
    }

    /**
     * Contains an EventItem element for each event to which an object should respond.
     *
     * @return an EventItem element for each event to which an object should respond.
     */
    public EventItemCollection getEventItems() {
        return m_EventItems;
    }

    /**
     * Contains elements for a document's header and footer.
     *
     * @return elements for a document's header and footer.
     */
    public HeaderFooter getHeaderFooter() {
        return m_HeaderFooter;
    }

    /**
     * Contains the DataConnection elements for the document.
     *
     * @return the DataConnection elements for the document.
     */
    public DataConnectionCollection getDataConnections() {
        return m_DataConnections;
    }

    /**
     * The Ribbon XML string that is passed to the document to customize the ribbon user interface.
     *
     * @return the Ribbon XML string that is passed to the document to customize the ribbon user interface.
     */
    public String getRibbonX() {
        return m_RibbonX;
    }

    /**
     * Sets the Ribbon XML string that is passed to the document to customize the ribbon user interface.
     *
     * @param value the new Ribbon XML string that is passed to the document to customize the ribbon user interface.
     */
    public void setRibbonX(String value) {
        m_RibbonX = value;
    }

    /**
     * The Ribbon XML string that is passed to the document to customize the Quick Access toolbar or the ribbon.
     *
     * @return the Ribbon XML string that is passed to the document to customize the Quick Access toolbar or the ribbon.
     */
    public String getUserCustomUI() {
        return m_UserCustomUI;
    }

    /**
     * Sets the Ribbon XML string that is passed to the document to customize the Quick Access toolbar or the ribbon.
     *
     * @param value the new Ribbon XML string that is passed to the document to customize the Quick Access toolbar or the ribbon.
     */
    public void setUserCustomUI(String value) {
        m_UserCustomUI = value;
    }

    /**
     * Stores information about diagram validation for the document.
     *
     * @return stores information about diagram validation for the document.
     */
    public Validation getValidation() {
        return m_Validation;
    }

    /**
     * XML value.
     *
     * @return XML value.
     */
    public SolutionXMLCollection getSolutionXMLs() {
        return m_SolutionXMLs;
    }
    
    void checkInterrupted() throws Exception
    {
        if (m_InterruptMonitor != null)
        {
            m_InterruptMonitor.checkInterrupt();
        }
    }

    /**
     * Gets and sets the interrupt monitor.
     *
     * @return and sets the interrupt monitor.
     */
    public AbstractInterruptMonitor getInterruptMonitor() {
        return m_InterruptMonitor;
    }

    /**
     * Sets the and sets the interrupt monitor.
     *
     * @param value the new interrupt monitor.
     */
    public void setInterruptMonitor(AbstractInterruptMonitor value) {
        m_InterruptMonitor = value;
    }

    Node getNode() {
        return m_Node;
    }

    String getNodeName() {
        return DiagramConst.DOCUMENT;
    }

    /**
     * Is default state of object
     */
    boolean isDefault() {
        return false;
    }

    FacadeMapper getFacadeMapper() {
        return m_FacadeMapper;
    }

    ThemeCollection getThemes() {
        return m_ThemeCol;
    }

    // PRIVATE METHODS
    private void init() {
        m_Node = new DiagramNode(this, null);
        m_StyleSheetCol = new StyleSheetCollection(getNode());
        m_MasterCol = new MasterCollection(getNode());
        m_PageCol = new PageCollection(getNode());
        m_DocumentProps = new DocumentProperties(getNode());
        m_DocumentSettings = new DocumentSettings(getNode());
        m_FontCollection = new FontCollection(getNode());
        m_ColorCollection = new ColorEntryCollection(getNode());
        m_DocumentSheet = new DocumentSheet(getNode());
        m_Windows = new WindowCollection(getNode());
        m_EventItems = new EventItemCollection(getNode());
        m_HeaderFooter = new HeaderFooter(getNode());
        m_DataConnections = new DataConnectionCollection(getNode());
        m_Validation = new Validation(getNode());
        m_ThemeCol = new ThemeCollection(getNode());
        m_SolutionXMLs = new SolutionXMLCollection(getNode());
    }

    private int addMasterToCollection(Master master) {
        // prevent keep masters with equal names
        Master nativeMaster = this.getMasters().getMasterByName(master.getName());
        if (nativeMaster == null) {
            nativeMaster = this.getMasters().getMasterByName(master.getNameU());
        }
        if (nativeMaster != null) {
            return nativeMaster.getID();
        } else {
            return MastersHelper.addMaster(this, master);
        }
    }

    // INTERNAL CLASS
    static class DiagramNode extends Node {
        private Diagram m_obj;

        DiagramNode(Diagram obj, Node parent) {
            super(obj.getNodeName(), parent);
            this.m_obj = obj;
        }

        DiagramNode(Diagram obj) {
            this(obj, null);
        }

        @Override
        boolean isDefault() {
            return getObj().isDefault();
        }

        Diagram getObj() {
            return m_obj;
        }
    }
}
