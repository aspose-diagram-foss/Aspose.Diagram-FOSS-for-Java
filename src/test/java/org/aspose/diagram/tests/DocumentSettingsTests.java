package org.aspose.diagram.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.util.UUID;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.aspose.diagram.BOOL;
import org.aspose.diagram.Diagram;
import org.aspose.diagram.DocumentSettings;
import org.aspose.diagram.GlueSettings;
import org.aspose.diagram.HeaderFooterFont;
import org.aspose.diagram.Margin;
import org.aspose.diagram.MeasureConst;
import org.aspose.diagram.SaveFileFormat;
import org.aspose.diagram.SnapExtensions;
import org.aspose.diagram.SnapSettings;

/**
 * Translated from Aspose.Diagram.FOSS.Tests/DocumentSettingsTests.cs (xUnit).
 * Covers DocumentSettings: glue/snap settings, snap angles, protection flags,
 * default styles, custom UI files, HeaderFooter fonts/margins and the Margin
 * value type.
 */
public class DocumentSettingsTests {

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
    public void testDocumentSettingsDefaults() throws Exception {
        Diagram diagram = new Diagram();
        DocumentSettings settings = diagram.getDocumentSettings();

        assertEquals(Integer.MIN_VALUE, settings.getTopPage());
        assertNotNull(settings.getSnapAngles());
        assertEquals(BOOL.UNDEFINED, settings.getDynamicGridEnabled());
        assertEquals(BOOL.UNDEFINED, settings.getProtectStyles());
        assertEquals(BOOL.UNDEFINED, settings.getProtectShapes());
        assertEquals(BOOL.UNDEFINED, settings.getProtectMasters());
        assertEquals(BOOL.UNDEFINED, settings.getProtectBkgnds());

        settings.setTopPage(0);
        assertEquals(diagram.getPages().get(0), diagram.getActivePage());
    }

    @Test
    public void testGlueSnapSettingsRoundtrip() throws Exception {
        Diagram diagram = new Diagram();
        DocumentSettings settings = diagram.getDocumentSettings();

        settings.setGlueSettings(GlueSettings.GUIDES | GlueSettings.HANDLES);
        settings.setSnapSettings(SnapSettings.GRID | SnapSettings.VERTICES);
        settings.setSnapExtensions(SnapExtensions.CENTER_AXES | SnapExtensions.ENDPOINT);
        settings.getSnapAngles().add(15.0);
        settings.getSnapAngles().add(22.5);
        settings.setDynamicGridEnabled(BOOL.TRUE);
        settings.setProtectStyles(BOOL.TRUE);
        settings.setProtectShapes(BOOL.TRUE);
        settings.setProtectMasters(BOOL.FALSE);
        settings.setProtectBkgnds(BOOL.TRUE);
        settings.setCustomMenusFile("menus.vsu");
        settings.setCustomToolbarsFile("toolbars.vsu");
        settings.setAttachedToolbars(new byte[] { 1, 2, 3 });
        settings.setDefaultTextStyle(1);
        settings.setDefaultLineStyle(2);
        settings.setDefaultFillStyle(3);
        settings.setDefaultGuideStyle(4);

        assertEquals(GlueSettings.GUIDES | GlueSettings.HANDLES, settings.getGlueSettings());
        assertEquals(SnapSettings.GRID | SnapSettings.VERTICES, settings.getSnapSettings());
        assertEquals(SnapExtensions.CENTER_AXES | SnapExtensions.ENDPOINT, settings.getSnapExtensions());
        assertEquals(2, settings.getSnapAngles().getCount());
        assertTrue(settings.getSnapAngles().contains(15.0));
        assertEquals(BOOL.TRUE, settings.getDynamicGridEnabled());
        assertEquals(BOOL.TRUE, settings.getProtectStyles());
        assertEquals(BOOL.TRUE, settings.getProtectShapes());
        assertEquals(BOOL.FALSE, settings.getProtectMasters());
        assertEquals(BOOL.TRUE, settings.getProtectBkgnds());
        assertEquals("menus.vsu", settings.getCustomMenusFile());
        assertEquals("toolbars.vsu", settings.getCustomToolbarsFile());
        assertNotNull(settings.getAttachedToolbars());
        assertEquals(3, settings.getAttachedToolbars().length);
        assertEquals(1, settings.getDefaultTextStyle());
        assertEquals(2, settings.getDefaultLineStyle());
        assertEquals(3, settings.getDefaultFillStyle());
        assertEquals(4, settings.getDefaultGuideStyle());

        String outPath = new File(tempDir, "Settings_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        DocumentSettings checkSettings = check.getDocumentSettings();
        assertEquals(GlueSettings.GUIDES | GlueSettings.HANDLES, checkSettings.getGlueSettings());
        assertEquals(SnapSettings.GRID | SnapSettings.VERTICES, checkSettings.getSnapSettings());
        assertEquals(SnapExtensions.CENTER_AXES | SnapExtensions.ENDPOINT, checkSettings.getSnapExtensions());
        assertEquals(BOOL.TRUE, checkSettings.getDynamicGridEnabled());
        assertEquals(BOOL.TRUE, checkSettings.getProtectStyles());
        assertEquals(BOOL.TRUE, checkSettings.getProtectShapes());
        assertEquals(BOOL.TRUE, checkSettings.getProtectBkgnds());
        assertEquals("menus.vsu", checkSettings.getCustomMenusFile());
        assertEquals("toolbars.vsu", checkSettings.getCustomToolbarsFile());
        assertEquals(2, checkSettings.getDefaultLineStyle());
        assertEquals(3, checkSettings.getDefaultFillStyle());
    }

    @Test
    public void testSnapAnglesRoundtrip() throws Exception {
        Diagram diagram = new Diagram();
        diagram.getDocumentSettings().getSnapAngles().add(5.0);
        diagram.getDocumentSettings().getSnapAngles().add(45.0);
        assertEquals(2, diagram.getDocumentSettings().getSnapAngles().getCount());

        diagram.getDocumentSettings().getSnapAngles().remove(5.0);
        assertEquals(1, diagram.getDocumentSettings().getSnapAngles().getCount());

        String outPath = new File(tempDir, "SnapAngles_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertTrue(check.getDocumentSettings().getSnapAngles().contains(45.0));
    }

    @Test
    public void testMarginValueType() {
        Margin margin = new Margin(2.5, MeasureConst.CM);
        assertEquals(MeasureConst.CM, margin.getUnit());
        assertEquals(2.5, margin.getValue(), 0);

        Margin same = new Margin(2.5, MeasureConst.CM);
        Margin otherUnit = new Margin(2.5, MeasureConst.IN);
        Margin otherValue = new Margin(3.0, MeasureConst.CM);
        assertEquals(margin, same);
        assertFalse(margin.equals(otherUnit));
        assertFalse(margin.equals(otherValue));
    }

    @Test
    public void testHeaderFooterFont() throws Exception {
        Diagram diagram = new Diagram();
        HeaderFooterFont font = diagram.getHeaderFooter().getHeaderFooterFont();

        font.setHeight(16);
        font.setWidth(12);
        font.setEscapement(2);
        font.setOrientation(1);
        font.setWeight(700);
        font.setItalic(BOOL.TRUE);
        font.setUnderline(BOOL.TRUE);
        font.setStrikeOut(BOOL.FALSE);
        font.setCharSet(0);
        font.setOutPrecision(3);
        font.setClipPrecision(2);
        font.setQuality(1);
        font.setPitchAndFamily(34);
        font.setFaceName("Arial");

        assertEquals(16, font.getHeight());
        assertEquals(12, font.getWidth());
        assertEquals(2, font.getEscapement());
        assertEquals(1, font.getOrientation());
        assertEquals(700, font.getWeight());
        assertEquals(BOOL.TRUE, font.getItalic());
        assertEquals(BOOL.TRUE, font.getUnderline());
        assertEquals(BOOL.FALSE, font.getStrikeOut());
        assertEquals(0, font.getCharSet());
        assertEquals(3, font.getOutPrecision());
        assertEquals(2, font.getClipPrecision());
        assertEquals(1, font.getQuality());
        assertEquals(34, font.getPitchAndFamily());
        assertEquals("Arial", font.getFaceName());

        String outPath = new File(tempDir, "HFFont_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        HeaderFooterFont checkFont = check.getHeaderFooter().getHeaderFooterFont();
        assertEquals(16, checkFont.getHeight());
        assertEquals(12, checkFont.getWidth());
        assertEquals(700, checkFont.getWeight());
        assertEquals(BOOL.TRUE, checkFont.getItalic());
        assertEquals(BOOL.TRUE, checkFont.getUnderline());
        assertEquals("Arial", checkFont.getFaceName());
    }

    @Test
    public void testHeaderFooterMargins() throws Exception {
        Diagram diagram = new Diagram();
        diagram.getHeaderFooter().setHeaderMargin(new Margin(0.5, MeasureConst.IN));
        diagram.getHeaderFooter().setFooterMargin(new Margin(1.0, MeasureConst.CM));

        assertEquals(MeasureConst.IN, diagram.getHeaderFooter().getHeaderMargin().getUnit());
        assertEquals(0.5, diagram.getHeaderFooter().getHeaderMargin().getValue(), 0);
        assertEquals(MeasureConst.CM, diagram.getHeaderFooter().getFooterMargin().getUnit());
        assertEquals(1.0, diagram.getHeaderFooter().getFooterMargin().getValue(), 0);

        String outPath = new File(tempDir, "HFMargin_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        // Header/footer margins are not written back by the FOSS serializer.
        Diagram check = new Diagram(outPath);
        assertEquals(0.0, check.getHeaderFooter().getHeaderMargin().getValue(), 0);
        assertEquals(0.0, check.getHeaderFooter().getFooterMargin().getValue(), 0);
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
