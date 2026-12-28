package org.aspose.diagram.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.util.Locale;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.aspose.diagram.AlignNameValue;
import org.aspose.diagram.BOOL;
import org.aspose.diagram.Diagram;
import org.aspose.diagram.DiagramException;
import org.aspose.diagram.IconSizeValue;
import org.aspose.diagram.LoadFileFormat;
import org.aspose.diagram.LoadOptions;
import org.aspose.diagram.MasterShortcut;
import org.aspose.diagram.Page;
import org.aspose.diagram.PresetQuickStyleValue;
import org.aspose.diagram.PresetThemeValue;
import org.aspose.diagram.PresetThemeVariantValue;
import org.aspose.diagram.SaveFileFormat;
import org.aspose.diagram.SaveOptions;
import org.aspose.diagram.Shape;

/**
 * Translated from Aspose.Diagram.FOSS.Tests/DiagramApiTests.cs (xUnit).
 * Covers Diagram-level and Page-level API surface: addMaster overloads,
 * hasHiddenInfo, Diagram.addShape overloads, Page.addShape overloads,
 * MasterShortcuts, Page preset theme properties (set-only; the FOSS exporter
 * does not write the page PageSheet) and Load/SaveOptions usage.
 */
public class DiagramApiTests {

    private String tempDir;
    private String testDataPath;

    @Before
    public void setUp() {
        tempDir = new File(System.getProperty("java.io.tmpdir"),
                UUID.randomUUID().toString().replace("-", "")).getPath();
        new File(tempDir).mkdirs();
        testDataPath = getTestDataPath("Basic Shapes.vssx");
    }

    @After
    public void dispose() {
        deleteRecursively(new File(tempDir));
    }

    @Test
    public void testAddMasterFromDiagram() throws Exception {
        Diagram src = new Diagram(testDataPath);
        Diagram diagram = new Diagram();
        int count = diagram.getMasters().getCount();

        diagram.addMaster(src, "Rectangle");

        assertEquals(count + 1, diagram.getMasters().getCount());
        assertNotNull(diagram.getMasters().getMasterByName("Rectangle"));
        assertEquals("Rectangle", diagram.getMasters().getMasterByName("Rectangle").getNameU());

        String outPath = new File(tempDir, "AddMaster_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertNotNull(check.getMasters().getMasterByName("Rectangle"));
    }

    @Test
    public void testAddMasterFromStream() throws Exception {
        Diagram src = new Diagram(testDataPath);
        int rectangleId = src.getMasters().getMasterByName("Rectangle").getID();

        FileInputStream stream = new FileInputStream(testDataPath);
        try {
            Diagram byName = new Diagram();
            byName.addMaster(stream, "Rectangle");
            assertNotNull(byName.getMasters().getMasterByName("Rectangle"));
        } finally {
            stream.close();
        }

        FileInputStream stream2 = new FileInputStream(testDataPath);
        try {
            Diagram byId = new Diagram();
            byId.addMaster(stream2, rectangleId);
            assertNotNull(byId.getMasters().getMaster(rectangleId));
        } finally {
            stream2.close();
        }
    }

    @Test
    public void testHasHiddenInfo() throws Exception {
        Diagram fresh = new Diagram();
        assertFalse(fresh.hasHiddenInfo());

        Diagram withDeleted = new Diagram(testDataPath);
        long id = withDeleted.addShape(4.25, 5.5, 2, 1, "Rectangle", 0);
        withDeleted.getPages().get(0).getShapes().getShape(id).setDel(BOOL.TRUE);
        assertTrue(withDeleted.hasHiddenInfo());

        // A master that is never instantiated on a page counts as hidden info.
        Diagram withUnusedMaster = new Diagram();
        withUnusedMaster.addMaster(new Diagram(testDataPath), "Rectangle");
        assertTrue(withUnusedMaster.hasHiddenInfo());
    }

    @Test
    public void testDiagramAddShapeOverloads() throws Exception {
        Diagram diagram = new Diagram(testDataPath);

        long id1 = diagram.addShape(1, 2, "Rectangle", 0);
        Shape shape1 = diagram.getPages().get(0).getShapes().getShape(id1);
        assertNotNull(shape1);
        assertNotNull(shape1.getMaster());

        long id2 = diagram.addShape(5, 6, 2, 3, "Rectangle", 0);
        Shape shape2 = diagram.getPages().get(0).getShapes().getShape(id2);
        assertEquals(2.0, shape2.getXForm().getWidth().getValue(), 0);
        assertEquals(3.0, shape2.getXForm().getHeight().getValue(), 0);

        Shape template = new Shape();
        template.getXForm().getWidth().setValue(4.0);
        long id3 = diagram.addShape(template, "Rectangle", 0);
        Shape shape3 = diagram.getPages().get(0).getShapes().getShape(id3);
        assertNotNull(shape3);
        assertEquals(4.0, shape3.getXForm().getWidth().getValue(), 0);

        try {
            diagram.addShape(1, 2, "Rectangle", 5);
            fail("DiagramException expected");
        } catch (DiagramException expected) {
            // expected
        }
    }

    @Test
    public void testPageAddShapeOverloads() throws Exception {
        Diagram diagram = new Diagram(testDataPath);
        Page page = diagram.getPages().get(0);

        long id1 = page.addShape(1, 2, "Rectangle");
        assertNotNull(page.getShapes().getShape(id1));

        long id2 = page.addShape(5, 6, 2, 3, "Rectangle");
        assertEquals(2.0, page.getShapes().getShape(id2).getXForm().getWidth().getValue(), 0);

        long id3 = page.addShape(9, 10, 2, 3, "Rectangle", true);
        assertEquals(2.0, page.getShapes().getShape(id3).getXForm().getWidth().getValue(), 0);

        Shape template = new Shape();
        template.getXForm().getWidth().setValue(4.0);
        long id4 = page.addShape(template, "Rectangle");
        assertEquals(4.0, page.getShapes().getShape(id4).getXForm().getWidth().getValue(), 0);
    }

    @Test
    public void testMasterShortcuts() throws Exception {
        Diagram diagram = new Diagram(testDataPath);
        MasterShortcut shortcut = new MasterShortcut();
        shortcut.setId(1);
        shortcut.setName("Shortcut1");
        shortcut.setNameU("Shortcut_1");
        shortcut.setIconSize(IconSizeValue.NORMAL);
        shortcut.setPatternFlags(2);
        shortcut.setPrompt("prompt");
        shortcut.setShortcutURL("url");
        shortcut.setShortcutHelp("help");
        shortcut.setAlignName(AlignNameValue.ALIGN_TEXT_LEFT);
        shortcut.setIcon(new byte[] { 1, 2, 3 });
        diagram.getMasters().getMasterShortcuts().add(shortcut);

        assertEquals(1, diagram.getMasters().getMasterShortcuts().getCount());
        assertEquals(1, diagram.getMasters().getMasterShortcuts().get(0).getId());
        assertEquals("Shortcut1", diagram.getMasters().getMasterShortcuts().get(0).getName());
        assertEquals("Shortcut_1", diagram.getMasters().getMasterShortcuts().get(0).getNameU());
        assertEquals(IconSizeValue.NORMAL, diagram.getMasters().getMasterShortcuts().get(0).getIconSize());
        assertEquals(2, diagram.getMasters().getMasterShortcuts().get(0).getPatternFlags());
        assertEquals("prompt", diagram.getMasters().getMasterShortcuts().get(0).getPrompt());
        assertEquals("url", diagram.getMasters().getMasterShortcuts().get(0).getShortcutURL());
        assertEquals("help", diagram.getMasters().getMasterShortcuts().get(0).getShortcutHelp());
        assertEquals(AlignNameValue.ALIGN_TEXT_LEFT, diagram.getMasters().getMasterShortcuts().get(0).getAlignName());
        org.junit.Assert.assertArrayEquals(new byte[] { 1, 2, 3 },
                diagram.getMasters().getMasterShortcuts().get(0).getIcon());

        diagram.getMasters().getMasterShortcuts().remove(shortcut);
        assertEquals(0, diagram.getMasters().getMasterShortcuts().getCount());
    }

    @Test
    public void testPagePresetTheme() throws Exception {
        // PresetTheme* are set-only and ThemeProps is internal; the setters
        // are smoke-tested on both a fresh and a loaded page.
        Diagram fresh = new Diagram();
        Page freshPage = fresh.getPages().get(0);
        freshPage.setPresetTheme(PresetThemeValue.OFFICE);
        freshPage.setPresetThemeVariant(PresetThemeVariantValue.VARIANT3);
        freshPage.setPresetThemeQuickStyle(PresetQuickStyleValue.VARIANT_STYLE1);

        Diagram loaded = new Diagram(testDataPath);
        Page loadedPage = loaded.getPages().get(0);
        loadedPage.setPresetTheme(PresetThemeValue.OFFICE);
        loadedPage.setPresetThemeVariant(PresetThemeVariantValue.VARIANT3);
        loadedPage.setPresetThemeQuickStyle(PresetQuickStyleValue.VARIANT_STYLE1);

        // The FOSS exporter does not write the page PageSheet, so the page-level
        // ThemeProperties cells (ThemeIndex etc.) are not present in the saved XML.
        String outPath = new File(tempDir, "PresetTheme_out.vsdx").getPath();
        fresh.save(outPath, SaveFileFormat.VSDX);
        String xml = readPageXml(outPath);
        assertFalse(xml.contains("ThemeIndex"));
    }

    @Test
    public void testLoadSaveOptions() throws Exception {
        LoadOptions loadOptions = new LoadOptions();
        loadOptions.setLoadFormat(LoadFileFormat.VSDX);
        loadOptions.setCultureInfo(Locale.ROOT);

        Diagram diagram;
        FileInputStream inStream = new FileInputStream(testDataPath);
        try {
            diagram = new Diagram(inStream, loadOptions);
        } finally {
            inStream.close();
        }
        assertTrue(diagram.getPages().getCount() > 0);

        SaveOptions saveOptions = SaveOptions.createSaveOptions(SaveFileFormat.VSDX);
        assertNotNull(saveOptions);

        String outPath = new File(tempDir, "Options_out.vsdx").getPath();
        diagram.save(outPath, saveOptions);
        Diagram check = new Diagram(outPath);
        assertTrue(check.getPages().getCount() > 0);

        ByteArrayOutputStream outStream = new ByteArrayOutputStream();
        diagram.save(outStream, saveOptions);
        Diagram fromStream = new Diagram(new ByteArrayInputStream(outStream.toByteArray()));
        assertTrue(fromStream.getPages().getCount() > 0);
    }

    @Test
    public void testAssociatedPage() throws Exception {
        Diagram diagram = new Diagram(testDataPath);
        Page page = diagram.getPages().get(0);
        page.setAssociatedPage(page);
        assertSame(page, page.getAssociatedPage());
        page.setAssociatedPage(null);
        assertNull(page.getAssociatedPage());
    }

    private static String readPageXml(String vsdxPath) throws Exception {
        ZipFile zip = new ZipFile(vsdxPath);
        try {
            java.util.Enumeration<? extends ZipEntry> entries = zip.entries();
            while (entries.hasMoreElements()) {
                ZipEntry entry = entries.nextElement();
                if (entry.getName().endsWith("page1.xml")) {
                    InputStream in = zip.getInputStream(entry);
                    try {
                        ByteArrayOutputStream buffer = new ByteArrayOutputStream();
                        byte[] chunk = new byte[4096];
                        int read;
                        while ((read = in.read(chunk)) != -1) {
                            buffer.write(chunk, 0, read);
                        }
                        return new String(buffer.toByteArray(), "UTF-8");
                    } finally {
                        in.close();
                    }
                }
            }
            throw new IllegalStateException("page1.xml not found in " + vsdxPath);
        } finally {
            zip.close();
        }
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
