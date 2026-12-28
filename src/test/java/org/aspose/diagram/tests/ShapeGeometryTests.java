package org.aspose.diagram.tests;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.util.UUID;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.aspose.diagram.Diagram;
import org.aspose.diagram.LineTo;
import org.aspose.diagram.LoadFileFormat;
import org.aspose.diagram.Master;
import org.aspose.diagram.SaveFileFormat;
import org.aspose.diagram.Shape;
import org.aspose.diagram.Txt;
import org.aspose.diagram.User;

/**
 * Translated from Aspose.Diagram.FOSS.Tests/ShapeGeometryTests.cs (xUnit).
 * Covers the shape creation pipeline: master-to-instance scaling of formulas,
 * inherited F values and the save/reload roundtrip.
 */
public class ShapeGeometryTests {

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

    private Diagram createDiagramWithShapes() throws Exception {
        Diagram diagram = new Diagram(getTestDataPath("Basic Shapes.vssx"));

        // Add a new rectangle shape
        long shapeId = diagram.addShape(4.25, 5.5, 2, 1, "Rectangle", 0);
        Shape rect = diagram.getPages().get(0).getShapes().getShape(shapeId);
        rect.getText().getValue().add(new Txt("Rectangle text."));

        // Add a new star shape
        shapeId = diagram.addShape(2.0, 5.5, 2, 2, "Star 7", 0);
        Shape star = diagram.getPages().get(0).getShapes().getShape(shapeId);
        star.getText().getValue().add(new Txt("Star text."));

        // Add a new hexagon shape
        shapeId = diagram.addShape(7.0, 5.5, 2, 2, "Hexagon", 0);
        Shape hex = diagram.getPages().get(0).getShapes().getShape(shapeId);
        hex.getText().getValue().add(new Txt("Hexagon text."));

        return diagram;
    }

    @Test
    public void testAddShapeScaledGeometry() throws Exception {
        Diagram diagram = createDiagramWithShapes();
        // Rectangle is the first added shape
        Shape shape = diagram.getPages().get(0).getShapes().getShape(1);

        assertEquals(2.0, shape.getXForm().getWidth().getValue(), 0);
        assertEquals(1.0, shape.getXForm().getHeight().getValue(), 0);
        // LocPinX = Width*0.5 is evaluated with the shape's own width, not the master's
        assertEquals(1.0, shape.getXForm().getLocPinX().getValue(), 0);
        assertEquals(0.5, shape.getXForm().getLocPinY().getValue(), 0);

        // Geometry is recreated with scaled coordinates (MoveTo + 4 LineTo)
        assertEquals(5, shape.getGeoms().get(0).getCoordinateCol().getCount());
        LineTo firstLineTo = (LineTo) shape.getGeoms().get(0).getCoordinateCol().get(1);
        assertEquals(2.0, firstLineTo.getX().getValue(), 0);
        assertEquals("Inh", firstLineTo.getX().getUfe().getF());

        // Connections are scaled as well
        assertEquals(1.0, shape.getConnections().get(0).getX().getValue(), 0);
        assertEquals("Inh", shape.getConnections().get(0).getX().getUfe().getF());
    }

    @Test
    public void testAddStarLocPin() throws Exception {
        Diagram diagram = createDiagramWithShapes();
        // Star 7 is the second added shape
        Shape star = diagram.getPages().get(0).getShapes().getShape(2);

        assertEquals(1.0, star.getXForm().getLocPinX().getValue(), 0);
        // LocPinY = Height*0.47395241803701 evaluated with Height = 2
        assertEquals(2.0 * 0.47395241803701, star.getXForm().getLocPinY().getValue(), 0);
    }

    @Test
    public void testInheritedUserFormulaAfterAddShape() throws Exception {
        Diagram diagram = createDiagramWithShapes();

        // Adding a shape rewrites the master user cell formula to "Inh"
        Master hexagon = diagram.getMasters().getMasterByName("Hexagon");
        User visVersion = hexagon.getShapes().get(0).getUsers().getUser("visVersion");
        assertEquals("Inh", visVersion.getValue().getUfev().getF());
        assertEquals("11", visVersion.getValue().getVal());
    }

    @Test
    public void testSaveReloadRoundtrip() throws Exception {
        Diagram diagram = createDiagramWithShapes();
        String outPath = new File(tempDir, "Roundtrip_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);

        Diagram diagramCheck = new Diagram(outPath, LoadFileFormat.VSDX);
        assertEquals(3, diagramCheck.getPages().get(0).getShapes().getCount());

        Shape rect = diagramCheck.getPages().get(0).getShapes().getShape(1);
        assertEquals(2.0, rect.getXForm().getWidth().getValue(), 0);
        assertEquals(1.0, rect.getXForm().getLocPinX().getValue(), 0);
        assertEquals("Rectangle text.", ((Txt) rect.getText().getValue().get(0)).getText());
        LineTo firstLineTo = (LineTo) rect.getGeoms().get(0).getCoordinateCol().get(1);
        assertEquals(2.0, firstLineTo.getX().getValue(), 0);

        // The saved master keeps F='Inh' on the user value cell
        User visVersion = diagramCheck.getMasters().getMasterByName("Hexagon")
                .getShapes().get(0).getUsers().getUser("visVersion");
        assertEquals("Inh", visVersion.getValue().getUfev().getF());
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
