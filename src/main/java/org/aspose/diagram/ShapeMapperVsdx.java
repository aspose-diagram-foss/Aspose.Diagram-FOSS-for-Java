package org.aspose.diagram;

/**
 * Mapper for ShapeMapperXML class (Vsdx).
 */
class ShapeMapperVsdx extends VsdxMapperDiagram {

    // Private fields
    private Diagram m_diagram;
    private Shape m_Shape;
    private Shape m_ParentShape;
    private int m_index;

    // Public Constructors
    ShapeMapperVsdx(Shape parentShape, int index, Diagram diagram, Shape shape, VsdxXmlHelper xmlHelper) {
        super(shape.getNode(), xmlHelper);
        this.m_ParentShape = parentShape;
        this.m_diagram = diagram;
        this.m_Shape = shape;
        this.m_index = index;
        initGroup();
    }

    // Protected methods

    @Override
    protected void readChildElements() throws Exception {
        XFormMapperVsdx xformV = new XFormMapperVsdx(m_Shape.getXForm(), getXmlHelperR());
        XForm1DMapperVsdx xform1DV = new XForm1DMapperVsdx(m_Shape.getXForm1D(), getXmlHelperR());
        ProtectionMapperVsdx protectionv = new ProtectionMapperVsdx(m_Shape.getProtection(), getXmlHelperR());
        LineMapperVsdx linev = new LineMapperVsdx(m_Shape.getLine(), getXmlHelperR());
        FillMapperVsdx fillv = new FillMapperVsdx(m_Shape.getFill(), getXmlHelperR());
        GradientLineMapperVsdx gradientLinev = new GradientLineMapperVsdx(m_Shape.getLine(), getXmlHelperR());
        GradientFillMapperVsdx gradientFillv = new GradientFillMapperVsdx(m_Shape.getFill(), getXmlHelperR());
        GroupMapperVsdx groupv = new GroupMapperVsdx(m_Shape.getGroup(), getXmlHelperR());
        EventMapperVsdx eventv = new EventMapperVsdx(m_Shape.getEvent(), getXmlHelperR());
        HelpMapperVsdx helpv = new HelpMapperVsdx(m_Shape.getHelp(), getXmlHelperR());
        LayoutMapperVsdx layoutv = new LayoutMapperVsdx(m_Shape.getLayout(), getXmlHelperR());
        TextXFormMapperVsdx textxformv = new TextXFormMapperVsdx(m_Shape.getTextXForm(), getXmlHelperR());
        TextBlockMapperVsdx textblockv = new TextBlockMapperVsdx(m_Shape.getTextBlock(), getXmlHelperR());
        ThemePropsMapperVsdx themev = new ThemePropsMapperVsdx(m_Shape.getThemeProps(), getXmlHelperR());
        MiscMapperVsdx miscv = new MiscMapperVsdx(m_Shape.getMisc(), getXmlHelperR());
        ForeignMapperVsdx foreignv = new ForeignMapperVsdx(m_Shape.getForeign(), getXmlHelperR());
        ImageMapperVsdx imagev = new ImageMapperVsdx(m_Shape.getImage(), getXmlHelperR());

        NullableString element = new NullableString();
        element.setValue("");
        while (m_vsdxXmlHelperR.readCellElement(element, getNode().getNodeName())) {
            xformV.loadChildElements(element.getValue());
            xform1DV.loadChildElements(element.getValue());
            protectionv.loadChildElements(element.getValue());
            themev.loadChildElements(element.getValue());
            linev.loadChildElements(element.getValue());
            fillv.loadChildElements(element.getValue());
            gradientLinev.loadChildElements(element.getValue());
            gradientFillv.loadChildElements(element.getValue());
            groupv.loadChildElements(element.getValue());
            eventv.loadChildElements(element.getValue());
            helpv.loadChildElements(element.getValue());
            layoutv.loadChildElements(element.getValue());
            textxformv.loadChildElements(element.getValue());
            textblockv.loadChildElements(element.getValue());
            miscv.loadChildElements(element.getValue());
            foreignv.loadChildElements(element.getValue());
            imagev.loadChildElements(element.getValue());

            switch (element.getValue()) {
                case DGConst.ACTION_TAG:
                    loadSmartTagDef();
                    break;
                case DGConst.TabsConst.TABS:
                    loadTabs();
                    break;
                case DGConst.ScratchConst.SCRATCH:
                    loadScratch();
                    break;
                case DGConst.ConnectionConst.CONNECTION:
                    loadConnection();
                    break;
                case DGConst.ControlConst.CONTROL:
                    loadControls();
                    break;
                case DGConst.UserConst.USER:
                    loadUsers();
                    break;
                case DGConst.ActConst.ACTION_VSDX:
                    loadActions();
                    break;
                case DGConst.PropConst.PROPERTY:
                    loadProps();
                    break;
                case "lc:Property":
                    loadLcProps();
                    break;
                case DGConst.CharConst.CHAR_VSDX:
                    loadChars();
                    break;
                case DGConst.GeomConst.GEOM_VSDX:
                    loadGeom();
                    break;
                case DGConst.HyperlinkConst.HYPERLINK:
                    loadHyperlinks();
                    break;
                case ShapeConst.SHAPES:
                    loadShapes();
                    break;
                case DGConst.TextConst.TEXT:
                    loadText();
                    break;
                case DGConst.ParaConst.PARA_VSDX:
                    loadParas();
                    break;
                case DGConst.FieldConst.FIELD:
                    loadFields();
                    break;
                case DGConst.ForeignDataConst.FOREIGN_DATA:
                    loadForeignData();
                    break;
                case DGConst.LayerMemConst.LAYER_MEMBER:
                    loadLayerMem();
                    break;
                case DGConst.DATA1:
                    loadData1();
                    break;
                case DGConst.DATA2:
                    loadData2();
                    break;
                case DGConst.DATA3:
                    loadData3();
                    break;
                case DGConst.SmartTagDefConst.SMART_TAG_DEF:
                    loadSmartTagDef();
                    break;
                case "ClippingPath":
                    loadClippingPath();
                    break;
            }
        }
        if (this.m_Shape.getMasterShape() != null) {
            setXFormInh();
        }
    }

    private void setXFormInh() {
        if (!m_Shape.getXForm().isHasAngle()) {
            m_Shape.getXForm().getAngle().getUfe().setF("Inh");
        }
        if (!m_Shape.getXForm().isHasFlipX()) {
            m_Shape.getXForm().getFlipX().getUfe().setF("Inh");
        }
        if (!m_Shape.getXForm().isHasFlipY()) {
            m_Shape.getXForm().getFlipY().getUfe().setF("Inh");
        }
        if (!m_Shape.getXForm().isHasWidth()) {
            m_Shape.getXForm().getWidth().getUfe().setF("Inh");
        }
        if (!m_Shape.getXForm().isHasHeight()) {
            m_Shape.getXForm().getHeight().getUfe().setF("Inh");
        }
        if (!m_Shape.getXForm().isHasLocPinX()) {
            m_Shape.getXForm().getLocPinX().getUfe().setF("Inh");
        }
        if (!m_Shape.getXForm().isHasLocPinY()) {
            m_Shape.getXForm().getLocPinY().getUfe().setF("Inh");
        }
        if (!m_Shape.getXForm().isHasPinX()) {
            m_Shape.getXForm().getPinX().getUfe().setF("Inh");
        }
        if (!m_Shape.getXForm().isHasPinY()) {
            m_Shape.getXForm().getPinY().getUfe().setF("Inh");
        }
        if (!m_Shape.getXForm().isHasResizeMode()) {
            m_Shape.getXForm().getResizeMode().getUfe().setF("Inh");
        }
    }

    @Override
    protected void readAttributes() {
        m_Shape.setID(getXmlHelperR().readAttributeLong(ShapeConst.ID, m_Shape.getID()));
        m_Shape.setDel(getXmlHelperR().readAttributeBool(ShapeConst.DEL, m_Shape.getDel()));
        loadMasterAndMasterShape();
        m_Shape.setUniqueID(getXmlHelperR().readAttributeGuid(ShapeConst.UNIQUE_ID, m_Shape.getUniqueID()));
        m_Shape.setName(getXmlHelperR().readAttribute(ShapeConst.NAME, m_Shape.getName()));
        m_Shape.setNameU(getXmlHelperR().readAttribute(ShapeConst.NAME_U, m_Shape.getNameU()));

        if (m_Shape.getName().equals("") && m_Shape.getNameU().equals("")) {
            if (m_Shape.getMaster() != null) {
            } else {
                m_Shape.setName("Sheet." + MiscUtils.longToString(m_Shape.getID()));
            }
        }

        String type = getXmlHelperR().readAttribute(ShapeConst.TYPE, ShareConst.EMPTY);
        if (!type.equals(ShareConst.EMPTY)) {
            m_Shape.setType(MiscUtils.typeValueFromString(type));
        }

        int fillStyleID = getXmlHelperR().readAttributeInt(ShapeConst.FILL_STYLE, ShareConst.INT_DEFAULT_);
        int lineStyleID = getXmlHelperR().readAttributeInt(ShapeConst.LINE_STYLE, ShareConst.INT_DEFAULT_);
        int textStyleID = getXmlHelperR().readAttributeInt(ShapeConst.TEXT_STYLE, ShareConst.INT_DEFAULT_);

        m_Shape.setFillStyle(m_diagram.getStyleSheets().getStyleSheet(fillStyleID));
        m_Shape.setLineStyle(m_diagram.getStyleSheets().getStyleSheet(lineStyleID));
        m_Shape.setTextStyle(m_diagram.getStyleSheets().getStyleSheet(textStyleID));
    }

    private void initGroup() {
        if (m_Shape.getGroup() != null) {
            m_Shape.getGroup().getSelectMode().setValue(SelectModeValue.UNDEFINED);
            m_Shape.getGroup().getDisplayMode().setValue(DisplayModeValue.UNDEFINED);
        }
    }

    void loadMasterAndMasterShape() {
        int masterId = getXmlHelperR().readAttributeInt(ShapeConst.MASTER, ShareConst.INT_DEFAULT_);
        long masterShapeId = getXmlHelperR().readAttributeLong(ShapeConst.MASTER_SHAPE, ShareConst.INT_DEFAULT_);

        if (masterId != ShareConst.INT_DEFAULT_) {
            if (m_ParentShape != null
                    && m_ParentShape.getMaster() != null
                    && m_ParentShape.getMaster().getID() == masterId
                    && masterShapeId == ShareConst.INT_DEFAULT_
                    && m_index < m_ParentShape.getMaster().getShapes().get(0).getShapes().size()) {
                m_Shape.setMasterShape(m_ParentShape.getMaster().getShapes().get(0).getShapes().get(m_index));
            } else {
                m_Shape.setMaster(m_diagram.getMasters().getMaster(masterId));
                if (m_Shape.getMaster() != null && m_Shape.getMaster().getShapes().size() == 1) {
                    m_Shape.setMasterShape(m_Shape.getMaster().getShapes().get(0));
                }
            }
        }

        if (m_ParentShape != null && m_ParentShape.getMaster() != null && masterShapeId != ShareConst.INT_DEFAULT_) {
            m_Shape.setMasterShape(m_ParentShape.getMaster().getShapes().findShape(masterShapeId));
            m_Shape.setMaster(m_ParentShape.getMaster());
        }

        if (m_Shape.getMasterShape() != null) {
            m_Shape.getXForm().setSetMasterValue(true);
            m_Shape.getXForm().getAngle().setValue(m_Shape.getMasterShape().getXForm().getAngle().getValue());
            m_Shape.getXForm().getFlipX().setValue(m_Shape.getMasterShape().getXForm().getFlipX().getValue());
            m_Shape.getXForm().getFlipY().setValue(m_Shape.getMasterShape().getXForm().getFlipY().getValue());
            m_Shape.getXForm().getLocPinX().setValue(m_Shape.getMasterShape().getXForm().getLocPinX().getValue());
            m_Shape.getXForm().getLocPinY().setValue(m_Shape.getMasterShape().getXForm().getLocPinY().getValue());
            m_Shape.getXForm().getPinX().setValue(m_Shape.getMasterShape().getXForm().getPinX().getValue());
            m_Shape.getXForm().getPinY().setValue(m_Shape.getMasterShape().getXForm().getPinY().getValue());
            m_Shape.getXForm().getWidth().setValue(m_Shape.getMasterShape().getXForm().getWidth().getValue());
            m_Shape.getXForm().getHeight().setValue(m_Shape.getMasterShape().getXForm().getHeight().getValue());
        }
    }

    void loadConnection() throws Exception {
        new ConnectionsMapperVsdx(m_Shape.getNode(), m_Shape.getConnections(), getXmlHelperR()).load();
    }

    void loadLayerMem() {
        loadValue(m_Shape.getLayerMem().getLayerMember());
    }

    void loadData1() {
        m_Shape.setData1(getXmlHelperR().readTextValue());
    }

    void loadData2() {
        m_Shape.setData2(getXmlHelperR().readTextValue());
    }

    void loadData3() {
        m_Shape.setData3(getXmlHelperR().readTextValue());
    }

    void loadClippingPath() {
        m_Shape.setClippingPath(getXmlHelperR().readAttribute(VsdxConst.V, ShareConst.EMPTY));
    }

    void loadControls() throws Exception {
        new ControlsMapperVsdx(m_Shape.getNode(), m_Shape.getControls(), getXmlHelperR()).load();
    }

    void loadUsers() throws Exception {
        new UsersMapperVsdx(m_Shape.getNode(), m_Shape.getUsers(), getXmlHelperR()).load();

    }

    void loadActions() throws Exception {
        new ActionsMapperVsdx(m_Shape.getNode(), m_Shape.getActs(), getXmlHelperR()).load();
    }

    void loadChars() throws Exception {
        new CharsMapperVsdx(m_Shape.getNode(), m_diagram, m_Shape.getChars(), getXmlHelperR()).load();
    }

    void loadGeom() throws Exception {
        Geom geom = new Geom(getNode());
        geom.setIX(getXmlHelperR().readAttributeInt(DGConst.IX, ShareConst.INT_DEFAULT));
        new GeomMapperVsdx(geom, getXmlHelperR()).load();
        getAttributesFromMaster(geom);
        m_Shape.getGeoms().add(geom);
    }

    void getAttributesFromMaster(Geom geom) {
        if (m_Shape.getMasterShape() != null) {
            Geom masterGeom = m_Shape.getMasterShape().getGeoms().getGeom(geom.getIX());
            if (masterGeom != null) {
                geom.getNoFill().setValue(!geom.getNoFill().isDefault() ? geom.getNoFill().getValue() : masterGeom.getNoFill().getValue());
                geom.getNoLine().setValue(!geom.getNoLine().isDefault() ? geom.getNoLine().getValue() : masterGeom.getNoLine().getValue());
                geom.getNoQuickDrag().setValue(!geom.getNoQuickDrag().isDefault() ? geom.getNoQuickDrag().getValue() : masterGeom.getNoQuickDrag().getValue());
                geom.getNoShow().setValue(!geom.getNoShow().isDefault() ? geom.getNoShow().getValue() : masterGeom.getNoShow().getValue());
                geom.getNoSnap().setValue(!geom.getNoSnap().isDefault() ? geom.getNoSnap().getValue() : masterGeom.getNoSnap().getValue());
            }
        }
    }

    void loadShapes() throws Exception {
        new ShapesMapperVsdx(m_Shape, m_diagram, m_Shape.getShapes(), getXmlHelperR()).load();
    }

    void loadHyperlinks() throws Exception {
        new HyperlinksMapperVsdx(m_Shape.getNode(), m_Shape.getHyperlinks(), getXmlHelperR()).load();
    }

    void loadTabs() throws Exception {
        new TabsMapperVsdx(m_Shape.getNode(), m_Shape.getTabsCollection(), getXmlHelperR()).load();
    }

    void loadScratch() throws Exception {
        new ScratchMapperVsdx(m_Shape.getNode(), m_Shape.getScratchs(), getXmlHelperR()).load();
    }

    void loadText() throws Exception {
        new TextMapperVsdx(m_Shape, getXmlHelperR()).load();
        m_Shape.setHasText(true);
    }

    void loadParas() throws Exception {
        new ParasMapperVsdx(m_Shape.getNode(), m_Shape.getParas(), m_diagram, getXmlHelperR()).load();
    }

    void loadFields() throws Exception {
        new FieldsMapperVsdx(m_Shape.getNode(), m_Shape.getFields(), getXmlHelperR()).load();
    }

    void loadForeignData() throws Exception {
        new ForeignDataMapperVsdx(m_Shape.getForeignData(), getXmlHelperR()).load();
    }

    void loadSmartTagDef() throws Exception {
        new SmartTagDefsMapperVsdx(getNode(), m_Shape.getSmartTagDefs(), getXmlHelperR()).load();
    }

    void loadLcProps() {
        NullableBool isText = new NullableBool();
        NullableString element = new NullableString();
        while (getXmlHelperR().readTextOrElement(isText, element, "Property")) {
            // skip the whole element
        }
    }

    void loadProps() throws Exception {
        new PropsMapperVsdx(m_Shape.getNode(), m_Shape.getProps(), getXmlHelperR()).load();
    }
}
