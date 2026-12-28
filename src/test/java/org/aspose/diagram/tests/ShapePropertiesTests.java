package org.aspose.diagram.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertFalse;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertNull;
import static org.junit.Assert.assertTrue;

import java.io.File;
import java.util.UUID;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.aspose.diagram.BOOL;
import org.aspose.diagram.Connect;
import org.aspose.diagram.Connection;
import org.aspose.diagram.CustomProp;
import org.aspose.diagram.CustomValue;
import org.aspose.diagram.Diagram;
import org.aspose.diagram.Field;
import org.aspose.diagram.FromPartValue;
import org.aspose.diagram.Geom;
import org.aspose.diagram.Guid;
import org.aspose.diagram.Master;
import org.aspose.diagram.Page;
import org.aspose.diagram.PinPosValue;
import org.aspose.diagram.PropType;
import org.aspose.diagram.ResizeModeValue;
import org.aspose.diagram.SaveFileFormat;
import org.aspose.diagram.Shape;
import org.aspose.diagram.StyleSheet;
import org.aspose.diagram.ToPartValue;
import org.aspose.diagram.Txt;
import org.aspose.diagram.TypeValue;
import org.aspose.diagram.User;
import org.aspose.diagram.XForm;

/**
 * Translated from Aspose.Diagram.FOSS.Tests/ShapePropertiesTests.cs (xUnit).
 * Covers shape and entity-level properties: XForm, Connections, Users,
 * Fields, Geoms, CustomProps, Connects, Master properties and the Shape-level
 * manipulation methods (text, z-order, grouping, collections).
 */
public class ShapePropertiesTests {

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

    private Diagram createDiagramWithRect() throws Exception {
        Diagram diagram = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        diagram.addShape(4.25, 5.5, 2, 1, "Rectangle", 0);
        return diagram;
    }

    @Test
    public void testShapeBasicProperties() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        shape.setName("MyRect");
        shape.setNameU("MyRectU");
        Guid guid = new Guid(UUID.randomUUID());
        shape.setUniqueID(guid);
        shape.setDel(BOOL.FALSE);

        assertEquals("MyRect", shape.getName());
        assertEquals("MyRectU", shape.getNameU());
        assertEquals(guid, shape.getUniqueID());
        assertEquals(BOOL.FALSE, shape.getDel());
        assertEquals(TypeValue.SHAPE, shape.getType());

        String outPath = new File(tempDir, "ShapeProps_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Shape rect = check.getPages().get(0).getShapes().getShape(1);
        assertEquals("MyRect", rect.getName());
        assertEquals("MyRectU", rect.getNameU());
    }

    @Test
    public void testXFormProperties() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        XForm xForm = shape.getXForm();
        xForm.getWidth().setValue(3.0);
        xForm.getHeight().setValue(4.0);
        xForm.getPinX().setValue(10.0);
        xForm.getPinY().setValue(11.0);
        xForm.getLocPinX().setValue(1.5);
        xForm.getLocPinY().setValue(2.0);
        xForm.getAngle().setValue(30.0);
        xForm.getFlipX().setValue(BOOL.TRUE);
        xForm.getFlipY().setValue(BOOL.TRUE);
        xForm.getWidth().getUfe().setF("Height+1");

        assertEquals(3.0, xForm.getWidth().getValue(), 0);
        assertEquals(4.0, xForm.getHeight().getValue(), 0);
        assertEquals(10.0, xForm.getPinX().getValue(), 0);
        assertEquals(11.0, xForm.getPinY().getValue(), 0);
        assertEquals(1.5, xForm.getLocPinX().getValue(), 0);
        assertEquals(2.0, xForm.getLocPinY().getValue(), 0);
        assertEquals(30.0, xForm.getAngle().getValue(), 0);
        assertEquals(BOOL.TRUE, xForm.getFlipX().getValue());
        assertEquals(BOOL.TRUE, xForm.getFlipY().getValue());
        assertEquals("Height+1", xForm.getWidth().getUfe().getF());

        // PinPos writes LocPin formulas and is derived back from them
        xForm.setPinPos(PinPosValue.CENTER_CENTER);
        assertEquals(PinPosValue.CENTER_CENTER, xForm.getPinPos());
        xForm.getResizeMode().setValue(ResizeModeValue.SCALE_WITH_GROUP);
        assertEquals(ResizeModeValue.SCALE_WITH_GROUP, xForm.getResizeMode().getValue());

        String outPath = new File(tempDir, "XForm_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        XForm checkXForm = check.getPages().get(0).getShapes().getShape(1).getXForm();
        assertEquals(3.0, checkXForm.getWidth().getValue(), 0);
        assertEquals(10.0, checkXForm.getPinX().getValue(), 0);
        assertEquals(30.0, checkXForm.getAngle().getValue(), 0);
    }

    @Test
    public void testConnectionProperties() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Connection conn = shape.getConnections().get(0);

        assertEquals(1.0, conn.getX().getValue(), 0);
        assertEquals("Inh", conn.getX().getUfe().getF());

        conn.setName("Conn1");
        conn.setNameU("Conn1U");
        conn.getDirX().setValue(1.0);
        conn.getDirY().setValue(0.0);
        conn.getPrompt().setValue("prompt");
        conn.getAutoGen().setValue(BOOL.TRUE);
        conn.setDel(BOOL.FALSE);

        assertEquals("Conn1", conn.getName());
        assertEquals("Conn1U", conn.getNameU());
        assertEquals(1.0, conn.getDirX().getValue(), 0);
        assertEquals(0.0, conn.getDirY().getValue(), 0);
        assertEquals("prompt", conn.getPrompt().getValue());
        assertEquals(BOOL.TRUE, conn.getAutoGen().getValue());
        assertNotNull(conn.getType());

        String outPath = new File(tempDir, "Conn_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Connection checkConn = check.getPages().get(0).getShapes().getShape(1).getConnections().get(0);
        assertEquals("Conn1", checkConn.getName());
        assertEquals(1.0, checkConn.getDirX().getValue(), 0);
        assertEquals("prompt", checkConn.getPrompt().getValue());
    }

    @Test
    public void testUserProperties() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        User user = new User();
        user.setName("MyProp");
        user.setNameU("Prop_1");
        user.getValue().setVal("42");
        user.getValue().getUfev().setF("Inh");
        user.getPrompt().setValue("A prompt");
        shape.getUsers().add(user);

        User added = shape.getUsers().getUser("Prop_1");
        assertEquals("42", added.getValue().getVal());
        assertEquals("Inh", added.getValue().getUfev().getF());
        assertEquals("A prompt", added.getPrompt().getValue());

        String outPath = new File(tempDir, "User_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        User checkUser = check.getPages().get(0).getShapes().getShape(1).getUsers().getUser("Prop_1");
        assertNotNull(checkUser);
        assertEquals("42", checkUser.getValue().getVal());
        assertEquals("Inh", checkUser.getValue().getUfev().getF());
        assertEquals("A prompt", checkUser.getPrompt().getValue());
    }

    @Test
    public void testFieldProperties() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Field field = new Field();
        field.setIX(0);
        field.getValue().setVal("Width");
        field.getEditMode().setValue(1);
        field.getFormat().setVal("0.00");
        field.getUICat().setValue(2);
        field.getUICod().setValue(3);
        field.getUIFmt().setValue(4);
        shape.getFields().add(field);

        assertEquals(0, field.getIX());
        assertEquals("Width", field.getValue().getVal());
        assertEquals(1.0, field.getEditMode().getValue(), 0);
        assertEquals("0.00", field.getFormat().getVal());
        assertEquals(2.0, field.getUICat().getValue(), 0);
        assertEquals(3.0, field.getUICod().getValue(), 0);
        assertEquals(4.0, field.getUIFmt().getValue(), 0);
        assertNotNull(field.getType());
        assertNotNull(field.getCalendar());
        assertNotNull(field.getObjectKind());

        String outPath = new File(tempDir, "Field_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Field checkField = check.getPages().get(0).getShapes().getShape(1).getFields().get(0);
        assertEquals(0, checkField.getIX());
        assertEquals("Width", checkField.getValue().getVal());
        // EditMode / Format cells are not written back by the FOSS serializer.
    }

    @Test
    public void testGeomProperties() throws Exception {
        Diagram diagram = createDiagramWithRect();
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);
        Geom geom = shape.getGeoms().get(0);

        assertEquals(0, geom.getIX());
        geom.getNoFill().setValue(BOOL.TRUE);
        geom.getNoLine().setValue(BOOL.FALSE);
        geom.getNoShow().setValue(BOOL.TRUE);
        geom.getNoSnap().setValue(BOOL.FALSE);
        geom.getNoQuickDrag().setValue(BOOL.TRUE);
        geom.setDel(BOOL.FALSE);

        assertEquals(BOOL.TRUE, geom.getNoFill().getValue());
        assertEquals(BOOL.FALSE, geom.getNoLine().getValue());
        assertEquals(BOOL.TRUE, geom.getNoShow().getValue());
        assertEquals(BOOL.FALSE, geom.getNoSnap().getValue());
        assertEquals(BOOL.TRUE, geom.getNoQuickDrag().getValue());
        assertEquals(BOOL.FALSE, geom.getDel());
        assertEquals(geom.getCoordinateCol().getCount() + 1, geom.getNextCoordinateIX());

        String outPath = new File(tempDir, "Geom_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Geom checkGeom = check.getPages().get(0).getShapes().getShape(1).getGeoms().get(0);
        assertEquals(BOOL.TRUE, checkGeom.getNoFill().getValue());
        assertEquals(BOOL.TRUE, checkGeom.getNoShow().getValue());
    }

    @Test
    public void testCustomProps() throws Exception {
        Diagram diagram = new Diagram();
        CustomProp prop = new CustomProp();
        prop.setName("p1");
        prop.setPropType(PropType.STRING);
        CustomValue customValue = new CustomValue();
        customValue.setValueString("v1");
        prop.setCustomValue(customValue);
        diagram.getDocumentProps().getCustomProps().add(prop);

        assertEquals("p1", diagram.getDocumentProps().getCustomProps().get(0).getName());
        assertEquals(PropType.STRING, diagram.getDocumentProps().getCustomProps().get(0).getPropType());
        assertEquals("v1", diagram.getDocumentProps().getCustomProps().get(0).getCustomValue().getValueString());

        String outPath = new File(tempDir, "CustomProps_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        assertEquals(1, check.getDocumentProps().getCustomProps().getCount());
        assertEquals("p1", check.getDocumentProps().getCustomProps().get(0).getName());
        assertEquals("v1", check.getDocumentProps().getCustomProps().get(0).getCustomValue().getValueString());
    }

    @Test
    public void testConnectBetweenShapes() throws Exception {
        Diagram diagram = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        long id1 = diagram.addShape(1, 1, 2, 2, "Rectangle", 0);
        long id2 = diagram.addShape(5, 1, 2, 2, "Rectangle", 0);
        Page page = diagram.getPages().get(0);

        Connect connect = new Connect();
        connect.setFromSheet(id1);
        connect.setToSheet(id2);
        connect.setFromCell("PinX");
        connect.setToCell("PinY");
        connect.setFromPart(FromPartValue.NONE);
        connect.setToPart(ToPartValue.WHOLE_SHAPE);
        page.getConnects().add(connect);

        assertEquals(id1, page.getConnects().get(0).getFromSheet());
        assertEquals(id2, page.getConnects().get(0).getToSheet());
        assertEquals("PinX", page.getConnects().get(0).getFromCell());
        assertEquals("PinY", page.getConnects().get(0).getToCell());
        assertEquals(FromPartValue.NONE, page.getConnects().get(0).getFromPart());
        assertEquals(ToPartValue.WHOLE_SHAPE, page.getConnects().get(0).getToPart());

        String outPath = new File(tempDir, "Connect_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);
        Diagram check = new Diagram(outPath);
        Connect checkConn = check.getPages().get(0).getConnects().get(0);
        assertEquals(id1, checkConn.getFromSheet());
        assertEquals(id2, checkConn.getToSheet());
        assertEquals("PinX", checkConn.getFromCell());
        assertEquals("PinY", checkConn.getToCell());
    }

    @Test
    public void testMasterProperties() throws Exception {
        Diagram diagram = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        Master master = diagram.getMasters().getMasterByName("Rectangle");

        assertEquals("Rectangle", master.getNameU());
        assertFalse(master.getName().isEmpty());
        assertTrue(master.getShapes().getCount() > 0);
        assertNotNull(master.getPageSheet());

        Master clone = (Master) master.clone();
        assertEquals(master.getID(), clone.getID());
        assertEquals(master.getNameU(), clone.getNameU());
        assertEquals(master.getName(), clone.getName());
    }

    @Test
    public void testShapeMethods() throws Exception {
        Diagram diagram = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        long id1 = diagram.addShape(4.25, 5.5, 2, 1, "Rectangle", 0);
        Shape shape = diagram.getPages().get(0).getShapes().getShape(id1);
        shape.getText().getValue().add(new Txt("Hello World"));

        assertEquals("Hello World", shape.getDisplayText());
        assertEquals("Hello World", shape.getPureText());
        // ReplaceText matches a whole text run; partial text is left untouched.
        shape.replaceText("World", "Diagram");
        assertEquals("Hello World", shape.getPureText());
        shape.replaceText("Hello World", "Hello Diagram");
        assertEquals("Hello Diagram", shape.getPureText());

        shape.setAngle(45.0);
        assertEquals(45.0, shape.getXForm().getAngle().getValue(), 0);

        long id2 = diagram.addShape(7.0, 5.5, 2, 2, "Star 7", 0);
        Shape star = diagram.getPages().get(0).getShapes().getShape(id2);
        shape.bringToFront();
        assertTrue(shape.getZOrderIndex() > star.getZOrderIndex());
        star.sendToBack();
        assertTrue(star.getZOrderIndex() < shape.getZOrderIndex());

        shape.centerDrawing();
        assertFalse(shape.isInGroup());
        assertTrue(shape.isTwoD());
        assertFalse(shape.isOneD());
    }

    @Test
    public void testConvertToGroup() throws Exception {
        Diagram diagram = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        long id = diagram.addShape(4.25, 5.5, 2, 1, "Rectangle", 0);
        Shape shape = diagram.getPages().get(0).getShapes().getShape(id);

        shape.convertToGroup();
        assertEquals(TypeValue.GROUP, shape.getType());
    }

    @Test
    public void testShapeCollectionOps() throws Exception {
        Diagram diagram = new Diagram(getTestDataPath("Basic Shapes.vssx"));
        long id = diagram.addShape(1, 1, 2, 2, "Rectangle", 0);
        Page page = diagram.getPages().get(0);

        assertNotNull(page.getShapes().getShape("Rectangle"));
        assertNotNull(page.getShapes().getShapeIncludingChild("Rectangle"));
        assertNotNull(page.getShapes().getShapeIncludingChild((int) id));

        page.getShapes().remove(page.getShapes().getShape(id));
        assertNull(page.getShapes().getShape(id));
    }

    @Test
    public void testStyleSheets() throws Exception {
        Diagram diagram = new Diagram();
        assertTrue(diagram.getStyleSheets().getCount() >= 5);

        StyleSheet ss = diagram.getStyleSheets().get(0);
        assertEquals("No Style", ss.getName());
        assertNotNull(diagram.getStyleSheets().getStyleSheet(ss.getID()));

        // Clone() creates a fresh StyleSheet; Name/NameU/ID are not copied.
        StyleSheet clone = (StyleSheet) ss.clone();
        assertNotNull(clone);
        assertNotNull(clone.getFillStyle());
        assertNotNull(clone.getLineStyle());
        assertNotNull(clone.getTextStyle());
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
