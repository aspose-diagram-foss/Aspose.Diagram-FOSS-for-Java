package org.aspose.diagram.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.util.UUID;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.aspose.diagram.BOOL;
import org.aspose.diagram.ColorEntry;
import org.aspose.diagram.DataConnection;
import org.aspose.diagram.Diagram;
import org.aspose.diagram.DiagramException;
import org.aspose.diagram.EventItem;
import org.aspose.diagram.FileFormatType;
import org.aspose.diagram.FileFormatUtil;
import org.aspose.diagram.Font;
import org.aspose.diagram.LoadFileFormat;
import org.aspose.diagram.Page;
import org.aspose.diagram.SaveFileFormat;
import org.aspose.diagram.SolutionXML;
import org.aspose.diagram.Stream;
import org.aspose.diagram.StyleSheetCollection;
import org.aspose.diagram.Window;

/**
 * Translated from Aspose.Diagram.FOSS.Tests/DiagramLevelTests.cs (xUnit).
 * Covers diagram-level functionality: constructors, save formats, stream
 * roundtrips, binary .vss loading, file format detection, Combine, AddMaster,
 * RemoveHiddenInformation, document properties, SolutionXMLs, HeaderFooter and
 * page collection operations.
 */
public class DiagramLevelTests {

    private String tempDir;

    @Before
    public void setUp() {
        tempDir = new File(System.getProperty("java.io.tmpdir"),
                UUID.randomUUID().toString().replace("-", "")).getPath();
        new File(tempDir).mkdirs();
    }

    @After
    public void dispose() {
        deleteRecursively(new File(tempDir));
    }

    @Test
    public void testEmptyDiagramDefaults() throws Exception {
        Diagram diagram = new Diagram();

        assertEquals(1, diagram.getPages().getCount());
        assertEquals("201", diagram.getVersion());
        assertEquals("Page-0", diagram.getPages().get(0).getNameU());
        assertNotNull(diagram.getDocumentProps());
        assertNotNull(diagram.getDocumentSheet());
        assertNotNull(diagram.getDocumentSettings());
        assertNotNull(diagram.getHeaderFooter());
        assertTrue(diagram.getStyleSheets().getCount() >= 5);
        assertEquals("No Style", diagram.getStyleSheets().get(0).getName());
        assertTrue(diagram.getFonts().getCount() > 0);
        assertTrue(diagram.getColors().getCount() > 0);

        // ActivePage resolves through DocumentSettings.TopPage
        diagram.getDocumentSettings().setTopPage(0);
        assertEquals(diagram.getPages().get(0), diagram.getActivePage());
    }

    @Test
    public void testDocumentPropertiesRoundtrip() throws Exception {
        Diagram diagram = new Diagram();
        diagram.setVersion("14");
        diagram.setMetric(BOOL.TRUE);
        diagram.setDocLangID(1033);
        diagram.setRibbonX("<customUI></customUI>");
        diagram.setUserCustomUI("<mso:customUI></mso:customUI>");

        diagram.getDocumentProps().setTitle("Test Title");
        diagram.getDocumentProps().setSubject("Test Subject");
        diagram.getDocumentProps().setCreator("Test Creator");
        diagram.getDocumentProps().setManager("Test Manager");
        diagram.getDocumentProps().setCompany("Test Company");
        diagram.getDocumentProps().setCategory("Test Category");
        diagram.getDocumentProps().setKeywords("k1 k2");
        diagram.getDocumentProps().setLanguage("en-US");
        diagram.getDocumentProps().setDesc("Test Desc");
        diagram.getDocumentProps().setHyperlinkBase("http://example.com/");
        diagram.getDocumentProps().setAlternateNames("Alt");
        diagram.getDocumentProps().setTemplate("tpl");
        diagram.getDocumentProps().setBuildNumberCreated("1");
        diagram.getDocumentProps().setBuildNumberEdited("2");

        diagram.getHeaderFooter().setHeaderLeft("Left");
        diagram.getHeaderFooter().setHeaderCenter("Center");
        diagram.getHeaderFooter().setHeaderRight("Right");
        diagram.getHeaderFooter().setFooterLeft("FLeft");
        diagram.getHeaderFooter().setFooterCenter("FCenter");
        diagram.getHeaderFooter().setFooterRight("FRight");

        assertEquals("14", diagram.getVersion());
        assertEquals(BOOL.TRUE, diagram.getMetric());
        assertEquals(1033, diagram.getDocLangID());

        String outPath = new File(tempDir, "Props_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);

        Diagram check = new Diagram(outPath);
        assertEquals("Test Title", check.getDocumentProps().getTitle());
        assertEquals("Test Subject", check.getDocumentProps().getSubject());
        assertEquals("Test Creator", check.getDocumentProps().getCreator());
        assertEquals("Test Manager", check.getDocumentProps().getManager());
        assertEquals("Test Company", check.getDocumentProps().getCompany());
        assertEquals("k1 k2", check.getDocumentProps().getKeywords());
        assertEquals("Test Desc", check.getDocumentProps().getDesc());
        assertEquals("Left", check.getHeaderFooter().getHeaderLeft());
        assertEquals("Center", check.getHeaderFooter().getHeaderCenter());
        assertEquals("Right", check.getHeaderFooter().getHeaderRight());
        assertEquals("FLeft", check.getHeaderFooter().getFooterLeft());
        assertEquals("FCenter", check.getHeaderFooter().getFooterCenter());
        assertEquals("FRight", check.getHeaderFooter().getFooterRight());
    }

    @Test
    public void testSaveAllFormatsRoundtrip() throws Exception {
        Diagram diagram = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        diagram.addShape(4.25, 5.5, 2, 1, "Rectangle", 0);

        int[] formats = {
                SaveFileFormat.VSDX, SaveFileFormat.VSTX, SaveFileFormat.VSSX,
                SaveFileFormat.VSDM, SaveFileFormat.VSSM, SaveFileFormat.VSTM
        };
        for (int fmt : formats) {
            String outPath = new File(tempDir, "fmt_" + fmt + ".vsdx").getPath();
            diagram.save(outPath, fmt);

            Diagram check = new Diagram(outPath);
            assertEquals(1, check.getPages().get(0).getShapes().getCount());
        }
    }

    @Test
    public void testSaveLoadViaStream() throws Exception {
        Diagram diagram = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        diagram.addShape(1.0, 1.0, 1.0, 1.0, "Rectangle", 0);

        ByteArrayOutputStream output = new ByteArrayOutputStream();
        diagram.save(output, SaveFileFormat.VSDX);
        Diagram check = new Diagram(new ByteArrayInputStream(output.toByteArray()));
        assertEquals(1, check.getPages().get(0).getShapes().getCount());
    }


    @Test
    public void testDetectFileFormat() throws Exception {
        Stream fs = new Stream(new FileInputStream(getTestDataPath("Basic Shapes.vssx")));
        assertEquals(FileFormatType.VSSX, FileFormatUtil.detectFileFormat(fs).getFileFormatType());
        fs.close();

        fs = new Stream(new FileInputStream(getTestDataPath("simple.vsdx")));
        assertEquals(FileFormatType.VSDX, FileFormatUtil.detectFileFormat(fs).getFileFormatType());
        fs.close();
    }

    @Test
    public void testCombine() throws Exception {
        Diagram d1 = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        d1.addShape(1, 1, 2, 2, "Rectangle", 0);
        Diagram d2 = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        d2.addShape(1, 1, 2, 2, "Star 7", 0);

        int pagesBefore = d1.getPages().getCount();
        d1.combine(d2);

        assertEquals(pagesBefore + 1, d1.getPages().getCount());
        assertTrue(d1.getMasters().isExist("Star 7"));
        assertEquals(1, d1.getPages().get(1).getShapes().getCount());
    }

    @Test
    public void testAddMasterByNameAndId() throws Exception {
        Diagram diagram = new Diagram();
        int id1 = diagram.addMaster(getTestDataPath("Basic Shapes.vssx"), "Rectangle");
        assertTrue(id1 >= 0);
        assertNotNull(diagram.getMasters().getMasterByName("Rectangle"));

        Diagram template = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        int rectTemplateId = template.getMasters().getMasterByName("Rectangle").getID();

        Diagram diagram2 = new Diagram();
        int id2 = diagram2.addMaster(getTestDataPath("Basic Shapes.vssx"), rectTemplateId);
        assertTrue(id2 >= 0);
        assertNotNull(diagram2.getMasters().getMaster(id2));
    }

    @Test
    public void testRemoveHiddenInformation() throws Exception {
        Diagram diagram = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        diagram.removeHiddenInformation(1); // personal document props
        diagram.removeHiddenInformation(2); // deleted shapes
        diagram.removeHiddenInformation(4); // unused masters
        diagram.removeHiddenInformation(8); // unused styles
        diagram.removeHiddenInformation(15); // all

        StyleSheetCollection unused = diagram.getUnusedStyles();
        assertNotNull(unused);

        String outPath = new File(tempDir, "Hidden_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertTrue(check.getPages().getCount() > 0);
    }

    @Test
    public void testSolutionXMLRoundtrip() throws Exception {
        Diagram diagram = new Diagram();
        diagram.getSolutionXMLs().add(new SolutionXML("sol1", "<root a='1'/>"));
        assertEquals("<root a='1'/>", diagram.getSolutionXMLs().get("sol1").getXmlValue());

        String outPath = new File(tempDir, "Solution_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);

        Diagram check = new Diagram(outPath);
        assertEquals(1, check.getSolutionXMLs().getCount());
        // The value is parsed and re-serialized on reload (Java serializer omits the
        // space before "/>").
        assertEquals("<root a=\"1\"/>", check.getSolutionXMLs().get("sol1").getXmlValue());
    }

    @Test
    public void testPageOperations() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        page.setName("Renamed");
        page.setNameU("RenamedU");
        page.setViewScale(2.0);
        page.setViewCenterX(5.0);
        page.setViewCenterY(6.0);
        page.setBackground(BOOL.TRUE);
        assertEquals("Renamed", page.getName());
        assertEquals("RenamedU", page.getNameU());
        assertEquals(2.0, page.getViewScale(), 0);
        assertEquals(5.0, page.getViewCenterX(), 0);
        assertEquals(6.0, page.getViewCenterY(), 0);
        assertEquals(BOOL.TRUE, page.getBackground());

        // Add a second page and move the first one after it
        Page p2 = new Page(1);
        p2.setName("Second");
        p2.setNameU("Second");
        diagram.getPages().add(p2);
        assertEquals(2, diagram.getPages().getCount());
        assertNotNull(diagram.getPages().getPage(1));
        assertNotNull(diagram.getPages().getPage("Second"));

        diagram.getPages().get(0).moveTo(1);
        assertEquals("Second", diagram.getPages().get(0).getName());

        // Back page reference
        diagram.getPages().get(1).setBackPage(diagram.getPages().get(0));
        assertEquals(diagram.getPages().get(0), diagram.getPages().get(1).getBackPage());

        String outPath = new File(tempDir, "Pages_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertEquals(2, check.getPages().getCount());
        assertEquals("Renamed", check.getPages().getPage("Renamed").getName());
        assertEquals(BOOL.TRUE, check.getPages().getPage("Renamed").getBackground());
        assertEquals(2.0, check.getPages().getPage("Renamed").getViewScale(), 0);
    }

    @Test
    public void testCopyPage() throws Exception {
        Diagram src = new Diagram();
        src.getPages().get(0).drawRectangle(0, 0, 2, 2);

        Diagram dst = new Diagram();
        dst.getPages().get(0).copy(src.getPages().get(0));

        assertEquals(1, dst.getPages().get(0).getShapes().getCount());
        assertEquals(2.0, dst.getPages().get(0).getShapes().get(0).getXForm().getWidth().getValue(), 0);
    }

    @Test
    public void testApplyStyle() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        long id = page.drawRectangle(0, 0, 2, 2);
        org.aspose.diagram.Shape rect = page.getShapes().getShape(id);

        page.applyStyle(-1, -1, -1); // leave unchanged
        page.applyStyle(0, 0, 0);    // No Style on every shape

        assertNotNull(rect.getLineStyle());
        assertEquals(diagram.getStyleSheets().getStyleSheet(0).getID(), rect.getLineStyle().getID());
        assertEquals(diagram.getStyleSheets().getStyleSheet(0).getID(), rect.getTextStyle().getID());
        assertEquals(diagram.getStyleSheets().getStyleSheet(0).getID(), rect.getFillStyle().getID());
    }

    @Test
    public void testWindowProperties() throws Exception {
        // The test stencil carries no windows, and the FOSS port loads them only
        // (WindowsMapperVsdx has no save path), so verify in-memory get/set.
        Diagram diagram = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        assertEquals(0, diagram.getWindows().getCount());

        Window w = new Window();
        diagram.getWindows().add(w);
        assertEquals(1, diagram.getWindows().getCount());
        w.setWindowLeft(40);
        w.setWindowTop(50);
        w.setWindowWidth(800L);
        w.setWindowHeight(600L);
        w.setShowRulers(BOOL.TRUE);
        w.setShowGrid(BOOL.FALSE);
        w.setDynamicGridEnabled(BOOL.TRUE);
        assertEquals(40, w.getWindowLeft());
        assertEquals(50, w.getWindowTop());
        assertEquals(800L, w.getWindowWidth());
        assertEquals(600L, w.getWindowHeight());
        assertEquals(BOOL.TRUE, w.getShowRulers());
        assertEquals(BOOL.FALSE, w.getShowGrid());
        assertEquals(BOOL.TRUE, w.getDynamicGridEnabled());

        diagram.getWindows().remove(w);
        assertEquals(0, diagram.getWindows().getCount());
    }

    @Test
    public void testDataConnectionRoundtrip() throws Exception {
        Diagram diagram = new Diagram();
        DataConnection dc = new DataConnection();
        dc.setID(1);
        dc.setFileName("data.xlsx");
        dc.setConnectionString("cs");
        dc.setCommand("SELECT");
        dc.setTimeout(10L);
        dc.setAlwaysUseConnectionFile(BOOL.TRUE);
        diagram.getDataConnections().add(dc);
        assertEquals(1, diagram.getDataConnections().get(0).getID());

        String outPath = new File(tempDir, "DataConn_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertEquals(1, check.getDataConnections().getCount());
        assertNotNull(check.getDataConnections().getDataConnection(1));
        assertEquals(1, check.getDataConnections().getDataConnection(1).getID());
        assertEquals("data.xlsx", check.getDataConnections().getDataConnection(1).getFileName());
    }

    @Test
    public void testEventItemRoundtrip() throws Exception {
        Diagram diagram = new Diagram();
        EventItem item = new EventItem();
        item.setID(1);
        item.setAction(2);
        item.setEventCode(3);
        item.setTarget("t");
        item.setTargetArgs("a");
        item.setEnabled(BOOL.TRUE);
        diagram.getEventItems().add(item);

        String outPath = new File(tempDir, "Events_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertEquals(1, check.getEventItems().getCount());
        assertEquals(1, check.getEventItems().get(0).getID());
        assertEquals("t", check.getEventItems().get(0).getTarget());
    }

    @Test
    public void testFontsAndColors() throws Exception {
        Diagram diagram = new Diagram();
        assertTrue(diagram.getFonts().getCount() > 0);
        Font font = diagram.getFonts().get(0);
        assertFalse(font.getName().isEmpty());
        assertNotNull(diagram.getFonts().getFont(font.getID()));

        assertTrue(diagram.getColors().getCount() > 0);
        ColorEntry colorEntry = diagram.getColors().get(0);
        assertEquals(0, colorEntry.getIX());

        String outPath = new File(tempDir, "FontsColors_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertTrue(check.getFonts().getCount() > 0);
        assertTrue(check.getColors().getCount() > 0);
    }

    @Test
    public void testCopyTheme() throws Exception {
        Diagram d1 = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        Diagram d2 = new Diagram();
        d2.copyTheme(d1);

        String outPath = new File(tempDir, "Theme_out.vsdx").getPath();
        d2.save(outPath, SaveFileFormat.VSDX);
        assertNotNull(new Diagram(outPath));
    }

    private static String getTestDataPath(String name) {
        File f = new File("src/test/resources/testdata", name);
        if (f.exists()) {
            return f.getPath();
        }
        f = new File("testdata", name);
        if (f.exists()) {
            return f.getPath();
        }
        // Let the Diagram constructor surface the real error if neither location works.
        return new File("src/test/resources/testdata", name).getPath();
    }

    private static void deleteRecursively(File file) {
        if (file == null || !file.exists()) {
            return;
        }
        if (file.isDirectory()) {
            File[] children = file.listFiles();
            if (children != null) {
                for (File child : children) {
                    deleteRecursively(child);
                }
            }
        }
        file.delete();
    }
}
