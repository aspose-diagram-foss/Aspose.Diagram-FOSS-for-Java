package org.aspose.diagram.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertSame;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.ByteArrayOutputStream;
import java.io.File;
import java.io.InputStream;
import java.util.UUID;
import java.util.zip.ZipEntry;
import java.util.zip.ZipFile;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.aspose.diagram.BOOL;
import org.aspose.diagram.Connect;
import org.aspose.diagram.ConnectedShapesFlags;
import org.aspose.diagram.ConnectorsTypeValue;
import org.aspose.diagram.Diagram;
import org.aspose.diagram.DiagramException;
import org.aspose.diagram.FromPartValue;
import org.aspose.diagram.GluedShapesFlags;
import org.aspose.diagram.Page;
import org.aspose.diagram.PresetColorMatricsValue;
import org.aspose.diagram.PresetStyleMatricsValue;
import org.aspose.diagram.RelationFlag;
import org.aspose.diagram.RelationShapeCollection;
import org.aspose.diagram.SaveFileFormat;
import org.aspose.diagram.Shape;
import org.aspose.diagram.ToPartValue;
import org.aspose.diagram.Txt;

/**
 * Translated from Aspose.Diagram.FOSS.Tests/ShapeRelationTests.cs (xUnit).
 * Covers shape relations and shape-level manipulation: Shape.copy,
 * connectedShapes/isConnected (paired Connect rows through a shared 1D connector),
 * gluedShapes/isGlued (1D connector glued to 2D shapes), dependsOnShapes via
 * Layout.Relationships DEPENDSON formulas, getRelationShapeCollection/getRelationFlag,
 * connectors type (set/getConnectorsType), preset theme styles and the
 * Master/MasterShape/ParentShape/RootShape hierarchy.
 */
public class ShapeRelationTests {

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

    private static Connect createConnect(long fromSheet, long toSheet, String fromCell, String toCell) {
        Connect connect = new Connect();
        connect.setFromSheet(fromSheet);
        connect.setToSheet(toSheet);
        connect.setFromCell(fromCell);
        connect.setToCell(toCell);
        connect.setFromPart(FromPartValue.NONE);
        connect.setToPart(ToPartValue.WHOLE_SHAPE);
        return connect;
    }

    @Test
    public void testShapeCopy() throws Exception {
        Diagram diagram = new Diagram(testDataPath);
        long id = diagram.addShape(4.25, 5.5, 2, 1, "Rectangle", 0);
        Shape source = diagram.getPages().get(0).getShapes().getShape(id);
        source.setName("CopiedSource");
        source.getXForm().getPinX().setValue(12.0);
        source.getXForm().getPinY().setValue(13.0);
        source.getText().getValue().add(new Txt("copy me"));

        Shape copy = new Shape();
        copy.copy(source);

        assertEquals(source.getName(), copy.getName());
        assertEquals(source.getXForm().getPinX().getValue(), copy.getXForm().getPinX().getValue(), 0);
        assertEquals(source.getXForm().getPinY().getValue(), copy.getXForm().getPinY().getValue(), 0);
        assertEquals(source.getXForm().getWidth().getValue(), copy.getXForm().getWidth().getValue(), 0);
        assertEquals(source.getXForm().getHeight().getValue(), copy.getXForm().getHeight().getValue(), 0);
        assertEquals("copy me", ((Txt) copy.getText().getValue().get(0)).getText());
        // The Protection section is not deep-copied by Shape.copy in the FOSS port;
        // the copy keeps the default Undefined cells.

        // The copy is not part of the page; the source is untouched.
        assertEquals(id, source.getID());
        assertNull(copy.getPage());
    }

    @Test
    public void testConnectedShapes() throws Exception {
        Diagram diagram = new Diagram(testDataPath);
        Page page = diagram.getPages().get(0);
        long lineId = page.drawLine(0, 0, 4, 3);
        long idA = diagram.addShape(1, 1, 2, 2, "Rectangle", 0);
        long idB = diagram.addShape(5, 1, 2, 2, "Rectangle", 0);
        long idC = diagram.addShape(9, 1, 2, 2, "Rectangle", 0);

        // Two Connect rows sharing the same FromSheet (the 1D connector) make
        // the two 2D shapes "connected" through it.
        page.getConnects().add(createConnect(lineId, idA, "EndX", "PinX"));
        page.getConnects().add(createConnect(lineId, idB, "EndX", "PinX"));
        Shape shapeA = page.getShapes().getShape(idA);
        Shape shapeB = page.getShapes().getShape(idB);
        Shape shapeC = page.getShapes().getShape(idC);

        long[] connected = shapeA.connectedShapes(ConnectedShapesFlags.CONNECTED_SHAPES_ALL_NODES, null);
        assertEquals(1, connected.length);
        assertEquals(idB, connected[0]);

        assertTrue(shapeA.isConnected(shapeB));
        assertFalse(shapeA.isConnected(shapeC));

        // ConnectedShapes is not supported on 1D shapes.
        try {
            page.getShapes().getShape(lineId)
                    .connectedShapes(ConnectedShapesFlags.CONNECTED_SHAPES_ALL_NODES, null);
            fail("DiagramException expected");
        } catch (DiagramException expected) {
            // expected
        }
    }

    @Test
    public void testConnectedShapesIncomingOutgoing() throws Exception {
        Diagram diagram = new Diagram(testDataPath);
        Page page = diagram.getPages().get(0);
        long lineId = page.drawLine(0, 0, 4, 3);
        Shape line = page.getShapes().getShape(lineId);
        line.getLine().getBeginArrow().setValue(0);
        line.getLine().getEndArrow().setValue(0);
        long idA = diagram.addShape(1, 1, 2, 2, "Rectangle", 0);
        long idB = diagram.addShape(5, 1, 2, 2, "Rectangle", 0);

        page.getConnects().add(createConnect(lineId, idA, "EndX", "PinX"));
        page.getConnects().add(createConnect(lineId, idB, "EndX", "PinX"));
        Shape shapeA = page.getShapes().getShape(idA);

        // FromCell "EndX" with no arrowheads: incoming nodes are found,
        // outgoing nodes are not.
        long[] incoming = shapeA.connectedShapes(ConnectedShapesFlags.CONNECTED_SHAPES_INCOMING_NODES, null);
        assertEquals(1, incoming.length);
        assertEquals(idB, incoming[0]);
        assertEquals(0, shapeA.connectedShapes(ConnectedShapesFlags.CONNECTED_SHAPES_OUTGOING_NODES, null).length);
    }

    @Test
    public void testGluedShapes() throws Exception {
        Diagram diagram = new Diagram(testDataPath);
        Page page = diagram.getPages().get(0);
        long lineId = page.drawLine(0, 0, 4, 3);
        long idA = diagram.addShape(1, 1, 2, 2, "Rectangle", 0);
        long idB = diagram.addShape(5, 1, 2, 2, "Rectangle", 0);

        // A 1D connector glued to a 2D shape: FromSheet = line, ToSheet = rectangle.
        page.getConnects().add(createConnect(lineId, idA, "EndX", "PinX"));
        Shape line = page.getShapes().getShape(lineId);
        Shape shapeA = page.getShapes().getShape(idA);
        Shape shapeB = page.getShapes().getShape(idB);

        // 2D shape -> glued 1D shapes (incoming keeps FromCell == EndX, outgoing keeps FromCell == BeginX).
        long[] all1D = shapeA.gluedShapes(GluedShapesFlags.GLUED_SHAPES_ALL_1_D, null, null);
        assertEquals(1, all1D.length);
        assertEquals(lineId, all1D[0]);
        assertEquals(lineId,
                shapeA.gluedShapes(GluedShapesFlags.GLUED_SHAPES_INCOMING_1_D, null, null)[0]);
        assertEquals(0, shapeA.gluedShapes(GluedShapesFlags.GLUED_SHAPES_OUTGOING_1_D, null, null).length);

        // 1D shape -> glued 2D shapes.
        long[] all2D = line.gluedShapes(GluedShapesFlags.GLUED_SHAPES_ALL_2_D, null, null);
        assertEquals(1, all2D.length);
        assertEquals(idA, all2D[0]);
        assertEquals(0, line.gluedShapes(GluedShapesFlags.GLUED_SHAPES_INCOMING_2_D, null, null).length);
        assertEquals(idA,
                line.gluedShapes(GluedShapesFlags.GLUED_SHAPES_OUTGOING_2_D, null, null)[0]);

        assertTrue(shapeA.isGlued(line));
        assertFalse(shapeA.isGlued(shapeB));
    }

    @Test
    public void testDependsOnShapes() throws Exception {
        Diagram diagram = new Diagram(testDataPath);
        Page page = diagram.getPages().get(0);
        long idA = diagram.addShape(1, 1, 2, 2, "Rectangle", 0);
        long idB = diagram.addShape(5, 1, 2, 2, "Rectangle", 0);
        Shape shapeA = page.getShapes().getShape(idA);
        Shape shapeB = page.getShapes().getShape(idB);

        shapeB.getLayout().getRelationships().getUfe().setF("DEPENDSON(1,Sheet." + idA + "!SheetRef)");

        // Shapes whose formula references shapeA.
        long[] depends = shapeA.dependsOnShapes();
        assertEquals(1, depends.length);
        assertEquals(idB, depends[0]);
        assertEquals(0, shapeB.dependsOnShapes().length);

        RelationShapeCollection relationShapes = shapeB.getRelationShapeCollection();
        assertEquals(1, relationShapes.getCount());
        assertEquals(idA, relationShapes.get(0).getShape().getID());
        assertEquals(RelationFlag.MEMBERS_OF_CONTAINER_SHAPES, relationShapes.get(0).getFlag());

        assertEquals(RelationFlag.MEMBERS_OF_CONTAINER_SHAPES, shapeB.getRelationFlag(shapeA));
        assertEquals(RelationFlag.UNDEFINED, shapeB.getRelationFlag(shapeB));
    }

    @Test
    public void testConnectorsType() throws Exception {
        Diagram diagram = new Diagram(testDataPath);
        Page page = diagram.getPages().get(0);
        long lineId = page.drawLine(0, 0, 4, 3);
        Shape line = page.getShapes().getShape(lineId);

        // drawLine leaves the routing cells at their defaults -> Undefined.
        assertEquals(ConnectorsTypeValue.UNDEFINED, line.getConnectorsType());

        line.setConnectorsType(ConnectorsTypeValue.STRAIGHT_LINES);
        assertEquals(ConnectorsTypeValue.STRAIGHT_LINES, line.getConnectorsType());

        line.setConnectorsType(ConnectorsTypeValue.CURVED_LINES);
        assertEquals(ConnectorsTypeValue.CURVED_LINES, line.getConnectorsType());

        line.setConnectorsType(ConnectorsTypeValue.RIGHT_ANGLE);
        assertEquals(ConnectorsTypeValue.RIGHT_ANGLE, line.getConnectorsType());
    }

    @Test
    public void testPresetThemeStyleMatrics() throws Exception {
        Diagram diagram = new Diagram(testDataPath);
        long id = diagram.addShape(4.25, 5.5, 2, 1, "Rectangle", 0);
        Shape shape = diagram.getPages().get(0).getShapes().getShape(id);

        shape.setPresetThemeStyleMatrics(PresetStyleMatricsValue.STYLE1, PresetColorMatricsValue.COLOR1);

        // ThemeProps is internal in the FOSS port, so the QuickStyle cells are
        // verified through the saved VSDX XML.
        String outPath = new File(tempDir, "ThemeStyle_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        String xml = readPageXml(outPath);
        assertTrue(xml.contains("QuickStyleLineMatrix"));
        assertTrue(xml.contains("QuickStyleLineColor"));
        assertTrue(xml.contains("V='1'"));
        assertTrue(xml.contains("V='200'"));
    }

    @Test
    public void testShapeMasterHierarchy() throws Exception {
        Diagram diagram = new Diagram(testDataPath);
        long id = diagram.addShape(4.25, 5.5, 2, 1, "Rectangle", 0);
        Shape shape = diagram.getPages().get(0).getShapes().getShape(id);

        assertNotNull(shape.getMaster());
        assertEquals("Rectangle", shape.getMaster().getNameU());
        assertNotNull(shape.getMasterShape());
        assertEquals(shape.getMaster().getShapes().get(0).getID(), shape.getMasterShape().getID());
        assertNull(shape.getParentShape());
        assertSame(shape, shape.getRootShape());

        String outPath = new File(tempDir, "MasterHierarchy_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Shape checkShape = check.getPages().get(0).getShapes().getShape(id);
        assertNotNull(checkShape.getMaster());
        assertEquals("Rectangle", checkShape.getMaster().getNameU());
        assertNotNull(checkShape.getMasterShape());
        assertSame(checkShape, checkShape.getRootShape());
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
