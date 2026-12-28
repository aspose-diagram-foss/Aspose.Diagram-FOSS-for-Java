package org.aspose.diagram;

import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Hashtable;

class DiagramMapperVsdx extends Mapper {
    private Diagram m_diagram;
    private VsdxOpcHelper m_vsdxOpcHelper;
    private Stream m_stream;
    private int m_format;
    private LoadOptions m_options;

    DiagramMapperVsdx(Diagram diagram, VsdxOpcHelper vsdxOpcHelper, LoadOptions options) {
        this.m_diagram = diagram;
        this.m_options = (options == null) ? new LoadOptions() : options;
        if (this.m_diagram.getColors().size() == 0) {
            DiagramMaker.setColors(this.m_diagram.getColors());
        }
        this.m_diagram.setVersion("15");
        this.m_vsdxOpcHelper = vsdxOpcHelper;
        this.m_diagram.getDocumentProps().setPreviewPicture(this.m_vsdxOpcHelper.getPreviewPicture());
    }

    DiagramMapperVsdx(Diagram diagram, Stream stream, int format) {
        this.m_options = new LoadOptions();
        this.m_diagram = diagram;
        this.m_format = format;
        this.m_stream = stream;
        if (this.m_diagram.getColors().size() == 0) {
            DiagramMaker.setColors(this.m_diagram.getColors());
        }
        this.m_diagram.setVersion("15");
    }

    /** Java alternative overload for callers that hold a raw InputStream (buffered in memory). */
    DiagramMapperVsdx(Diagram diagram, InputStream stream, int format) {
        this(diagram, new Stream(stream), format);
    }

    @Override
    void load() throws Exception {
        if ((this.m_options.getLoadFilter().getLoadDataFilterOptions() & LoadDataFilterOptions.DOCUMENT_PROPERTIES) != 0) {
            VsdxXmlHelperR docCoreHelper = getXmlHelperR(VsdxConst.OpcPartName.DOC_CORE_PROPERTIES);
            if (docCoreHelper != null) {
                new DocumentPropertiesMapperVsdx(this.m_diagram.getDocumentProps(), docCoreHelper).load();
            }
            VsdxXmlHelperR docPHelper = getXmlHelperR(VsdxConst.OpcPartName.DOC_PROPERTIES);
            if (docPHelper != null) {
                new DocumentPropertiesMapperVsdx(this.m_diagram.getDocumentProps(), docPHelper).load();
            }
            VsdxXmlHelperR docCustomHelper = getXmlHelperR(VsdxConst.OpcPartName.DOC_CUSTOM_PROPERTIES);
            if (docCustomHelper != null) {
                new DocCustomPropertiesMapperVsdx(this.m_diagram, docCustomHelper).load();
            }
        }
        if (this.m_options.getLoadFilter().getLoadDataFilterOptions() != LoadDataFilterOptions.DOCUMENT_PROPERTIES) {
            if (this.m_options.getLoadFilter().getLoadDataFilterOptions() != LoadDataFilterOptions.ALL
                    && (this.m_options.getLoadFilter().getLoadDataFilterOptions() & LoadDataFilterOptions.FONT) != 0) {
                VsdxXmlHelperR docHelper = getXmlHelperR(VsdxConst.OpcPartName.VISIO_DOCUMENT);
                if (docHelper == null) {
                    return;
                }
                new VisioDocumentMapperVsdx(this.m_diagram, docHelper).load();
                return;
            } else {
                VsdxXmlHelperR docHelper = getXmlHelperR(VsdxConst.OpcPartName.VISIO_DOCUMENT);
                if (docHelper == null) {
                    return;
                }
                new VisioDocumentMapperVsdx(this.m_diagram, docHelper).load();
            }
            this.loadThemes();
            this.loadMasters();
            this.loadPages(this.m_options);

            loadValidation();
            loadCustomUI();
            loadDataConnections();
            if ((this.m_options.getLoadFilter().getLoadDataFilterOptions() & LoadDataFilterOptions.SOLUTION_XML) != 0) {
                loadSolutionXMLs();
            }
            VsdxXmlHelperR helper = getXmlHelperR(VsdxConst.OpcPartName.COMMENTS);
            if (helper != null) {
                new CommentsMapperVsdx(this.m_diagram, helper).load();
            }
            new WindowsMapperVsdx(this.m_diagram, getXmlHelperR(VsdxConst.OpcPartName.WINDOWS)).load();
        }
    }

    void loadRecordsets() {
        VsdxXmlHelperR helper = getXmlHelperR(VsdxConst.OpcPartName.RECORDSETS);
    }

    void loadDataConnections() throws Exception {
        VsdxXmlHelperR helper = getXmlHelperR(VsdxConst.OpcPartName.CONNECTIONS);
        if (helper != null) {
            new DataConnectionsMapperVsdx(this.m_diagram, helper).load();
        }
    }

    void loadSolutionXMLs() throws Exception {
        VsdxXmlHelperR helper = getXmlHelperR(VsdxConst.OpcPartName.SOLUTIONS);
        if (helper != null) {
            new SolutionsMapperVsdx(this.m_diagram, helper).load();
            for (SolutionXML solution : this.m_diagram.getSolutionXMLs()) {
                VsdxXmlHelperR shelper = getXmlHelperR(VsdxConst.OpcPartName.SOLUTIONS, solution.getRelId(), false);
                if (shelper != null) {
                    new SolutionMapperVsdx(this.m_diagram, solution, shelper).load();
                }
            }
        }
    }

    private void loadValidation() {
        InputStream doc = this.m_vsdxOpcHelper.getDocument(VsdxConst.OpcPartName.VALIDATION);
        if (doc != null) {
            this.m_diagram.openXMLKeepData.hasValidation = true;
            XMLHelperR xmlHelperR = new XMLHelperR(doc);
            if (xmlHelperR.readElement(DiagramConst.VALIDATION)) {
                new ValidationMapperXML(this.m_diagram.getValidation(), xmlHelperR).load();
            }
        }
    }

    private void loadCustomUI() {
        VsdxXmlHelperR helper = getXmlHelperR(VsdxConst.OpcPartName.CUSTOM_UI);
        if (helper != null) {
            this.m_diagram.setRibbonX(helper.readWholeXmlValue("xml"));
        }
    }

    private void loadPages(LoadOptions options) throws Exception {
        this.m_diagram.checkInterrupted();
        ArrayList ps = new ArrayList();
        boolean isLoading = true;
        if (options != null) {
            ps = options.getPages();
        }
        new PagesMapperVsdx(this.m_diagram, getXmlHelperR(VsdxConst.OpcPartName.PAGES)).load();
        for (Page itemPage : this.m_diagram.getPages()) {
            if (ps.size() > 0) {
                for (int i = 0; i < ps.size(); i++) {
                    if (ps.get(i) instanceof Integer) {
                        int index = ((Integer) ps.get(i)).intValue();
                        if (itemPage.getIndex() != index) {
                            isLoading = false;
                            continue;
                        } else {
                            isLoading = true;
                            break;
                        }
                    }
                }
            }

            VsdxXmlHelperR helper = getXmlHelperR(VsdxConst.OpcPartName.PAGES, itemPage.getRelId(), true);
            if (helper != null && isLoading) {
                new PageContentMapperVsdx(this.m_diagram, itemPage, helper).load();
            }
        }
        this.setPageBackground();
    }

    private void setPageBackground() {
        for (Page page : this.m_diagram.getPages()) {
            page.setBackPage(this.m_diagram.getPages().getPage(page.getBackPageID()));
            if (page.getBackPage() != null) {
                Page background = this.m_diagram.getPages().getPage(page.getBackPage().getID());
                if (background != null) {
                    background.setBackground(BOOL.TRUE);
                }
            }
        }
        this.m_diagram.getPages().sortBackground();
    }

    private void loadMasters() throws Exception {
        this.m_diagram.checkInterrupted();
        VsdxXmlHelperR masterXmlHelper = getXmlHelperR(VsdxConst.OpcPartName.MASTERS);
        if (masterXmlHelper != null) {
            new MastersMapperVsdx(this.m_diagram, masterXmlHelper).load();
            for (Master itemMaster : this.m_diagram.getMasters()) {
                VsdxXmlHelperR helper = getXmlHelperR(VsdxConst.OpcPartName.MASTERS, itemMaster.getRelId(), true);
                if (helper != null) {
                    new ShapesMapperVsdx(null, this.m_diagram, itemMaster.getShapes(), helper).load();
                }
            }
        }
    }

    private void loadThemes() throws Exception {
        loadPresetTheme(0);

        // Read the other themes. But they will regroup when used in page or shape, so there is DrawingThemeVariant class.
        for (OpcPackagePart itemPart : this.m_vsdxOpcHelper.getDocumentsByContentType(VsdxConst.OpcPartContentType.THEME)) {
            if (itemPart.getStream().length() > 0) {
                Theme theme = new Theme(this.m_diagram.getThemes().getNode());
                theme.setKeepZip(this.m_diagram.openXMLKeepData.originFile.zFile);
                theme.m_KeepFn = itemPart.getName().substring(1);

                new ThemeMapperVsdx(theme, new VsdxXmlHelperR(itemPart.getStream(), false)).load();
                this.m_diagram.getThemes().add(theme);
            }
        }
        if (this.m_diagram.getThemes().size() == 1) {
            loadPresetTheme(34); 
        }
    }

    Theme loadPresetTheme(int index) throws Exception {
        String filepath = Theme.getThemeTemplateName(index);
        Theme theme = new Theme(this.m_diagram.getThemes().getNode());
        ThemeMapperVsdx themeReader = new ThemeMapperVsdx(theme,
                new VsdxXmlHelperR(PalSystem.fetchResourceStream(filepath), false));
        themeReader.load();
        this.m_diagram.getThemes().add(theme);
        return theme;
    }

    private VsdxXmlHelperR getXmlHelperR(String opcPartName) {
        InputStream doc = this.m_vsdxOpcHelper.getDocument(opcPartName);
        if (doc != null) {
            return new VsdxXmlHelperR(doc, false);
        } else {
            return null;
        }
    }

    private VsdxXmlHelperR getXmlHelperR(String opcParentPartName, String relId, boolean isGetEncoding) throws IOException {
        InputStream doc = null;
        String path = this.m_vsdxOpcHelper.getDocumentPath(opcParentPartName, relId);
        if (path != null) {
            doc = this.m_vsdxOpcHelper.getDocument(path);
        }
        Hashtable ole = this.m_vsdxOpcHelper.getImages(opcParentPartName, relId);
        if (doc != null && doc.available() != 0) {
            return new VsdxXmlHelperR(doc, ole, isGetEncoding);
        } else {
            return null;
        }
    }

    @Override
    void save() {
        ExpWhole.writeToZip(this.m_diagram, this.m_stream, this.m_format);
    }
}
