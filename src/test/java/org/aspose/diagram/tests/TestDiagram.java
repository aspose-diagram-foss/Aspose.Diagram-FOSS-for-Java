package org.aspose.diagram.tests;

import static org.junit.Assert.assertEquals;

import java.io.File;
import java.util.UUID;

import org.junit.After;
import org.junit.Before;
import org.junit.Test;

import org.aspose.diagram.Diagram;
import org.aspose.diagram.LoadFileFormat;
import org.aspose.diagram.SaveFileFormat;
import org.aspose.diagram.Shape;
import org.aspose.diagram.Txt;

/**
 * Translated from Aspose.Diagram.FOSS.Tests/TestDiagram.cs (xUnit).
 * xUnit [Fact] -> JUnit 4 @Test; Dispose() -> @After cleanup.
 */
public class TestDiagram {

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
    public void testCreateDiagram() throws Exception {
        // Gradle runs tests with the project directory (Java/) as working directory.
        // Fallback path supports running from Java/tests directly.
        String path = getTestDataPath("Basic Shapes.vssx");

        // Create a new diagram
        Diagram diagram = new Diagram(path);

        // Add a new rectangle shape
        long shapeId = diagram.addShape(4.25, 5.5, 2, 1, "Rectangle", 0);
        Shape shape = diagram.getPages().get(0).getShapes().getShape(shapeId);
        shape.getText().getValue().add(new Txt("Rectangle text."));

        // Add a new star shape
        shapeId = diagram.addShape(2.0, 5.5, 2, 2, "Star 7", 0);
        shape = diagram.getPages().get(0).getShapes().getShape(shapeId);
        shape.getText().getValue().add(new Txt("Star text."));

        // Add a new hexagon shape
        shapeId = diagram.addShape(7.0, 5.5, 2, 2, "Hexagon", 0);
        shape = diagram.getPages().get(0).getShapes().getShape(shapeId);
        shape.getText().getValue().add(new Txt("Hexagon text."));

        // Save the new diagram
        String outPath = new File(tempDir, "CreatingDiagramWithAspose_out.vsdx").getPath();
        diagram.save(outPath, SaveFileFormat.VSDX);

        Diagram diagramCheck = new Diagram(outPath, LoadFileFormat.VSDX);
        assertEquals(3, diagramCheck.getPages().get(0).getShapes().getCount());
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
