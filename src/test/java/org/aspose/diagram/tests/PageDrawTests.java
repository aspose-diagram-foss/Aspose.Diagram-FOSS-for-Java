package org.aspose.diagram.tests;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.junit.Assert.fail;

import java.io.File;
import java.util.UUID;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.aspose.diagram.Annotation;
import org.aspose.diagram.Coordinate;
import org.aspose.diagram.Diagram;
import org.aspose.diagram.DiagramException;
import org.aspose.diagram.Ellipse;
import org.aspose.diagram.LineTo;
import org.aspose.diagram.LoadFileFormat;
import org.aspose.diagram.MoveTo;
import org.aspose.diagram.Page;
import org.aspose.diagram.PointF;
import org.aspose.diagram.PolylineTo;
import org.aspose.diagram.RelCubBezTo;
import org.aspose.diagram.RelLineTo;
import org.aspose.diagram.RelMoveTo;
import org.aspose.diagram.SaveFileFormat;
import org.aspose.diagram.Shape;
import org.aspose.diagram.SplineKnot;
import org.aspose.diagram.SplineStart;
import org.aspose.diagram.Txt;
import org.aspose.diagram.TypeValue;

/**
 * Translated from Aspose.Diagram.FOSS.Tests/PageDrawTests.cs (xUnit).
 * Covers Page drawing, text and comment creation: DrawLine, DrawRectangle,
 * DrawOwal, DrawPolyline, DrawBezier, DrawSpline, AddText and AddComment.
 */
public class PageDrawTests {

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
    public void testDrawLine() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        // 3-4-5 triangle: width = sqrt(4^2 + 3^2) = 5
        long id = page.drawLine(1.0, 1.0, 5.0, 4.0);
        Shape shape = page.getShapes().getShape(id);

        assertTrue(shape.isOneD());
        assertEquals(5.0, shape.getXForm().getWidth().getValue(), 0);
        assertEquals(0.0, shape.getXForm().getHeight().getValue(), 0);
        assertEquals(3.0, shape.getXForm().getPinX().getValue(), 0);
        assertEquals(2.5, shape.getXForm().getPinY().getValue(), 0);
        assertEquals(Math.atan2(3, 4), shape.getXForm().getAngle().getValue(), 1e-10);
        assertEquals(5.0, shape.getXForm1D().getBeginX().getValue(), 0);
        assertEquals(1.0, shape.getXForm1D().getBeginY().getValue(), 0);
        assertEquals(1.0, shape.getXForm1D().getEndX().getValue(), 0);
        assertEquals(4.0, shape.getXForm1D().getEndY().getValue(), 0);
        assertEquals(Long.toString(id), shape.getNameU());

        // MoveTo + LineTo with Width-based formulas
        assertEquals(2, shape.getGeoms().get(0).getCoordinateCol().getCount());
        assertTrue(shape.getGeoms().get(0).getCoordinateCol().get(0) instanceof MoveTo);
        assertTrue(shape.getGeoms().get(0).getCoordinateCol().get(1) instanceof LineTo);
        assertEquals("Width*0",
                ((MoveTo) shape.getGeoms().get(0).getCoordinateCol().get(0)).getX().getUfe().getF());
        assertEquals("Width*1",
                ((LineTo) shape.getGeoms().get(0).getCoordinateCol().get(1)).getX().getUfe().getF());
    }

    @Test
    public void testDrawRectangle() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        long id = page.drawRectangle(1.0, 1.0, 5.0, 3.0);
        Shape shape = page.getShapes().getShape(id);

        assertEquals(4.0, shape.getXForm().getWidth().getValue(), 0);
        assertEquals(2.0, shape.getXForm().getHeight().getValue(), 0);
        assertEquals(3.0, shape.getXForm().getPinX().getValue(), 0);
        assertEquals(2.0, shape.getXForm().getPinY().getValue(), 0);
        assertEquals("Width*0.5", shape.getXForm().getLocPinX().getUfe().getF());
        assertEquals("Height*0.5", shape.getXForm().getLocPinY().getUfe().getF());
        assertEquals(Long.toString(id), shape.getNameU());

        // RelMoveTo + 4 RelLineTo (AddRectangle uses relative rows)
        assertEquals(5, shape.getGeoms().get(0).getCoordinateCol().getCount());
        assertTrue(shape.getGeoms().get(0).getCoordinateCol().get(0) instanceof RelMoveTo);
        assertTrue(shape.getGeoms().get(0).getCoordinateCol().get(1) instanceof RelLineTo);
        assertTrue(shape.getGeoms().get(0).getCoordinateCol().get(4) instanceof RelLineTo);
    }

    @Test
    public void testDrawOwal() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        long id = page.drawOwal(1.0, 1.0, 5.0, 3.0);
        Shape shape = page.getShapes().getShape(id);

        assertEquals(4.0, shape.getXForm().getWidth().getValue(), 0);
        assertEquals(2.0, shape.getXForm().getHeight().getValue(), 0);
        assertEquals(3.0, shape.getXForm().getPinX().getValue(), 0);
        assertEquals(2.0, shape.getXForm().getPinY().getValue(), 0);
        assertEquals(2.0, shape.getXForm().getLocPinX().getValue(), 0);
        assertEquals(1.0, shape.getXForm().getLocPinY().getValue(), 0);

        assertContainsRow(shape, Ellipse.class);
    }

    @Test
    public void testDrawLineWithPointsArray() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        double[] xy = { 0, 0, 1, 1, 2, 0 };
        long id = page.drawLine(1.0, 2.0, 2.0, 1.0, xy);
        Shape shape = page.getShapes().getShape(id);

        assertEquals(2.0, shape.getXForm().getWidth().getValue(), 0);
        assertEquals(1.0, shape.getXForm().getHeight().getValue(), 0);
        assertEquals(1.0, shape.getXForm().getPinX().getValue(), 0);
        assertEquals(2.0, shape.getXForm().getPinY().getValue(), 0);

        // MoveTo + 2 LineTo
        assertEquals(3, shape.getGeoms().get(0).getCoordinateCol().getCount());
        assertTrue(shape.getGeoms().get(0).getCoordinateCol().get(0) instanceof MoveTo);
        assertTrue(shape.getGeoms().get(0).getCoordinateCol().get(1) instanceof LineTo);
        assertTrue(shape.getGeoms().get(0).getCoordinateCol().get(2) instanceof LineTo);
    }

    @Test
    public void testDrawLineWithPoints() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        PointF[] points = {
                new PointF(0, 0), new PointF(2, 0), new PointF(2, 2), new PointF(0, 2)
        };
        long id = page.drawLine(3.0, 3.0, 2.0, 2.0, points);
        Shape shape = page.getShapes().getShape(id);

        assertEquals(2.0, shape.getXForm().getWidth().getValue(), 0);
        assertEquals(2.0, shape.getXForm().getHeight().getValue(), 0);
        assertEquals(3.0, shape.getXForm().getPinX().getValue(), 0);
        assertEquals(3.0, shape.getXForm().getPinY().getValue(), 0);

        // MoveTo + 3 LineTo
        assertEquals(4, shape.getGeoms().get(0).getCoordinateCol().getCount());
        assertTrue(shape.getGeoms().get(0).getCoordinateCol().get(3) instanceof LineTo);
    }

    @Test
    public void testDrawPolyline() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        double[] xy = { 0, 0, 1, 2, 3, 0 };
        long id = page.drawPolyline(xy);
        Shape shape = page.getShapes().getShape(id);

        assertEquals(3.0, shape.getXForm().getWidth().getValue(), 0);
        assertEquals(2.0, shape.getXForm().getHeight().getValue(), 0);
        assertEquals(0.0, shape.getXForm().getPinX().getValue(), 0);
        assertEquals(0.0, shape.getXForm().getPinY().getValue(), 0);

        assertContainsRow(shape, MoveTo.class);
        assertContainsRow(shape, PolylineTo.class);
    }

    @Test
    public void testDrawBezier() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        PointF[] points = {
                new PointF(0, 0), new PointF(1, 4), new PointF(3, 4), new PointF(4, 0)
        };
        long id = page.drawBezier(2.0, 2.0, 4.0, 4.0, points);
        Shape shape = page.getShapes().getShape(id);

        assertEquals(4.0, shape.getXForm().getWidth().getValue(), 0);
        assertEquals(4.0, shape.getXForm().getHeight().getValue(), 0);
        assertContainsRow(shape, MoveTo.class);
        assertContainsRow(shape, RelCubBezTo.class);

        // Fewer than 3 points must throw
        try {
            page.drawBezier(0, 0, 1, 1, new PointF[] { new PointF(0, 0), new PointF(1, 1) });
            fail("Expected DiagramException for fewer than 3 points");
        } catch (DiagramException e) {
            assertTrue(e.getMessage().contains("length of points"));
        }
    }

    @Test
    public void testDrawSpline() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        PointF[] points = {
                new PointF(0, 0), new PointF(2, 4), new PointF(4, 0)
        };
        long id = page.drawSpline(2.0, 2.0, 4.0, 4.0, points);
        Shape shape = page.getShapes().getShape(id);

        assertContainsRow(shape, SplineStart.class);
        assertContainsRow(shape, SplineKnot.class);
    }

    @Test
    public void testAddText() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        Shape shape = page.addText(2.0, 3.0, 4.0, 2.0, "Hello", "Arial", "#ff0000", 12.0);

        assertEquals(TypeValue.SHAPE, shape.getType());
        assertEquals(4.0, shape.getXForm().getWidth().getValue(), 0);
        assertEquals(2.0, shape.getXForm().getHeight().getValue(), 0);
        assertEquals(2.0, shape.getXForm().getPinX().getValue(), 0);
        assertEquals(3.0, shape.getXForm().getPinY().getValue(), 0);
        assertEquals(2.0, shape.getXForm().getLocPinX().getValue(), 0);
        assertEquals(1.0, shape.getXForm().getLocPinY().getValue(), 0);
        assertEquals(0.0, shape.getXForm().getAngle().getValue(), 0);
        assertEquals("Hello", ((Txt) shape.getText().getValue().get(0)).getText());
        assertEquals("0", shape.getLine().getLineColor().getValue());
        assertEquals(0, shape.getLine().getLinePattern().getValue());
        assertEquals("#ffffff", shape.getFill().getFillForegnd().getValue());
        assertEquals("#000000", shape.getFill().getFillBkgnd().getValue());
        assertEquals(1, shape.getFill().getFillPattern().getValue());
        assertEquals("#000000", shape.getFill().getShdwForegnd().getValue());
        assertEquals("#ffffff", shape.getFill().getShdwBkgnd().getValue());
        assertEquals(0, shape.getFill().getShdwPattern().getValue());
        assertEquals(1.0, shape.getFill().getFillForegndTrans().getValue(), 0);
        assertEquals(1, shape.getChars().getCount());
        assertEquals("Arial", shape.getChars().get(0).getFontName().getValue());
        assertEquals("#ff0000", shape.getChars().get(0).getColor().getValue());
        assertEquals(12.0, shape.getChars().get(0).getSize().getValue(), 0);
    }

    @Test
    public void testAddTextDefaultFormatting() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        Shape shape = page.addText(1.0, 1.0, 2.0, 1.0, "Plain");

        assertEquals("Plain", ((Txt) shape.getText().getValue().get(0)).getText());
        assertEquals(0, shape.getChars().getCount());
        assertEquals(1.0, shape.getXForm().getLocPinX().getValue(), 0);
        assertEquals(0.5, shape.getXForm().getLocPinY().getValue(), 0);
    }

    @Test
    public void testAddCommentById() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        long rectId = page.drawRectangle(0, 0, 1, 1);
        page.addComment(rectId, "a comment");

        assertEquals(1, page.getPageSheet().getAnnotations().getCount());
        Annotation annotation = page.getPageSheet().getAnnotations().get(0);
        assertEquals("a comment", annotation.getComment().getValue());
        assertEquals((int) rectId, annotation.getShapeID());
        assertEquals(0, annotation.getIX());
        assertEquals(1033, annotation.getLangID().getValue());
        assertEquals(0, annotation.getMarkerIndex().getValue());
        assertEquals(1, annotation.getReviewerID().getValue());
        assertNotNull(annotation.getDate().getValue());

        assertEquals(1, diagram.getDocumentSheet().getReviewers().getCount());
        assertEquals(1, diagram.getDocumentSheet().getReviewers().get(0).getReviewerID().getValue());
    }

    @Test
    public void testAddCommentByShape() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        long rectId = page.drawRectangle(0, 0, 1, 1);
        Shape shape = page.getShapes().getShape(rectId);
        page.addComment(shape, "c2");

        assertEquals(1, page.getPageSheet().getAnnotations().getCount());
        assertEquals("c2", page.getPageSheet().getAnnotations().get(0).getComment().getValue());
        assertEquals((int) rectId, page.getPageSheet().getAnnotations().get(0).getShapeID());
    }

    @Test
    public void testAddCommentAtCoordinates() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        page.addComment(2.5, 3.5, "pinned comment");

        assertEquals(1, page.getPageSheet().getAnnotations().getCount());
        Annotation annotation = page.getPageSheet().getAnnotations().get(0);
        assertEquals(2.5, annotation.getX().getValue(), 0);
        assertEquals(3.5, annotation.getY().getValue(), 0);
        assertEquals("pinned comment", annotation.getComment().getValue());
        assertEquals(1, annotation.getReviewerID().getValue());
        assertEquals(1033, annotation.getLangID().getValue());
    }

    @Test
    public void testAddTextAndCommentsPersistAfterSaveReload() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        long rectId = page.drawRectangle(0, 0, 4, 2);
        page.addComment(rectId, "rect comment");
        page.addComment(2.0, 1.0, "free comment");
        Shape textShape = page.addText(1.0, 5.0, 2.0, 1.0, "Caption");

        String outPath = new File(tempDir, "Comments_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);

        Diagram check = new Diagram(outPath, LoadFileFormat.VSDX);
        Page checkPage = check.getPages().get(0);
        // Comments are annotations on the page sheet, not shapes: rectangle + text = 2 shapes.
        assertEquals(2, checkPage.getShapes().getCount());
        assertEquals(2, checkPage.getPageSheet().getAnnotations().getCount());
        assertEquals("rect comment", checkPage.getPageSheet().getAnnotations().get(0).getComment().getValue());
        assertEquals((int) rectId, checkPage.getPageSheet().getAnnotations().get(0).getShapeID());
        assertEquals("free comment", checkPage.getPageSheet().getAnnotations().get(1).getComment().getValue());
        // X/Y pin cells of an annotation are not written back by the FOSS serializer.
        assertEquals("Caption",
                ((Txt) checkPage.getShapes().getShape(textShape.getID()).getText().getValue().get(0)).getText());
    }

    @Test
    public void testDrawShapesPersistAfterSaveReload() throws Exception {
        Diagram diagram = new Diagram();
        Page page = diagram.getPages().get(0);
        long lineId = page.drawLine(0, 0, 10, 0);
        long rectId = page.drawRectangle(0, 0, 4, 2);
        long owalId = page.drawOwal(0, 0, 4, 2);
        long polylineId = page.drawPolyline(new double[] { 0, 0, 2, 2, 4, 0 });
        long bezierId = page.drawBezier(0, 0, 4, 4,
                new PointF[] { new PointF(0, 0), new PointF(1, 4), new PointF(3, 4), new PointF(4, 0) });
        long splineId = page.drawSpline(0, 0, 4, 4,
                new PointF[] { new PointF(0, 0), new PointF(2, 4), new PointF(4, 0) });
        page.addText(1, 1, 2, 1, "Text");
        assertEquals(7, page.getShapes().getCount());

        String outPath = new File(tempDir, "Draw_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);

        Diagram check = new Diagram(outPath, LoadFileFormat.VSDX);
        assertEquals(7, check.getPages().get(0).getShapes().getCount());
        assertEquals(10.0, check.getPages().get(0).getShapes().getShape(lineId).getXForm().getWidth().getValue(), 0);
        assertEquals(4.0, check.getPages().get(0).getShapes().getShape(rectId).getXForm().getWidth().getValue(), 0);
        assertContainsRow(check.getPages().get(0).getShapes().getShape(owalId), Ellipse.class);
        assertContainsRow(check.getPages().get(0).getShapes().getShape(bezierId), RelCubBezTo.class);
        assertContainsRow(check.getPages().get(0).getShapes().getShape(splineId), SplineKnot.class);
        assertContainsRow(check.getPages().get(0).getShapes().getShape(polylineId), PolylineTo.class);
    }

    private static void assertContainsRow(Shape shape, Class<? extends Coordinate> rowType) {
        for (Coordinate coordinate : shape.getGeoms().get(0).getCoordinateCol()) {
            if (rowType.isInstance(coordinate)) {
                return;
            }
        }
        fail("Expected a " + rowType.getSimpleName() + " row in the geometry");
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
