# Aspose.Diagram-FOSS-for-Java

Aspose.Diagram FOSS for Java is an MIT-licensed Microsoft Visio library for Java. It provides an Aspose.Diagram-style API for creating, loading, editing, and saving Visio .vsdx formats. Developers can create diagrams from scratch as well as easily load existing files and manipulate the elements of the diagram. This library has been ported from https://github.com/aspose-diagram-foss/Aspose.Diagram-FOSS-for-.NET

## Highlights

- Aspose.Diagram-compatible API surface for common VSDX scenarios
- `.vsdx` load/save from file paths and streams
- Read the properties of different objects of the diagram
- Manipulate Visio document properties
- Get all Props value for a Shape
- Support of drawing Polyline and Bezier shapes

## Installation

```xml
<dependency>
    <groupId>org.aspose</groupId>
    <artifactId>aspose-diagram-foss</artifactId>
    <version>26.12.0</version>
</dependency>
```

## Product Links

- Open-source product page: <https://products.aspose.org/diagram>
- Aspose.Diagram product page: <https://products.aspose.com/diagram>

## Quick start

### Create a new diagram with master file, then save to vsdx format

```java
import org.aspose.diagram.Diagram;
import org.aspose.diagram.SaveFileFormat;
import org.aspose.diagram.Shape;
import org.aspose.diagram.Txt;

String path = "src/test/resources/testdata/Basic Shapes.vssx";
// Create a new diagram with master file path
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
diagram.save("CreatingDiagramWithAspose_out.vsdx", SaveFileFormat.VSDX);
```

### Load vsdx file and print document properties

```java
import org.aspose.diagram.Diagram;

String path = "src/test/resources/testdata/simple.vsdx";
// Load test vsdx file
Diagram diagram = new Diagram(path);

// Display Visio version and document modification time at different stages
System.out.println("Visio Instance Version : " + diagram.getVersion());
System.out.println("Full Build Number Created : " + diagram.getDocumentProps().getBuildNumberCreated());
System.out.println("Full Build Number Edited : " + diagram.getDocumentProps().getBuildNumberEdited());
System.out.println("Date Created : " + diagram.getDocumentProps().getTimeCreated());
System.out.println("Date Last Edited : " + diagram.getDocumentProps().getTimeEdited());
System.out.println("Date Last Printed : " + diagram.getDocumentProps().getTimePrinted());
System.out.println("Date Last Saved : " + diagram.getDocumentProps().getTimeSaved());
System.out.println("CustomProps Length " + diagram.getDocumentProps().getCustomProps().getCount());
```

## Building and testing

- import `pom.xml` as a Maven project in IntelliJ IDEA or Eclipse and run
  the JUnit 4 suite (96 tests), or use the plain javac workflow described in
  [AGENTS.md](AGENTS.md)

See [`AGENTS.md`](AGENTS.md) for AI coding agents

## License

MIT. See [LICENSE](https://github.com/aspose-diagram-foss/Aspose.Diagram-FOSS-for-Java/blob/master/LICENSE).

## Support

- Issues: <https://github.com/aspose-diagram-foss/Aspose.Diagram-FOSS-for-Java/issues>
