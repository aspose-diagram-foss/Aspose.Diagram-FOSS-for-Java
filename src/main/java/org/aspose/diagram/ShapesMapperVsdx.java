package org.aspose.diagram;

/**
 * Mapper for Shapes Collection class (Vsdx).
 */
class ShapesMapperVsdx extends VsdxMapper {
    // Private fields
    private ShapeCollection m_shapes;
    private Diagram m_diagram;
    private Shape m_ParentShape;
    private int index = 0;

    /**
     * Mapper for Shapes Collection class (Vsdx).
     *
     * @param parentShape parent shape
     * @param diagram     diagram instance
     * @param shapes      shape collection
     * @param xmlHelper   XML helper
     */
    ShapesMapperVsdx(Shape parentShape, Diagram diagram, ShapeCollection shapes, VsdxXmlHelper xmlHelper) {
        super(shapes.getNode(), xmlHelper);
        this.m_ParentShape = parentShape;
        this.m_shapes = shapes;
        this.m_diagram = diagram;
    }

    /**
     * Reads child elements. Overrides VsdxMapper.readChildElements().
     * @throws Exception 
     */
    @Override
    protected void readChildElements() throws Exception {
        NullableString element = new NullableString();
        element.setValue("");

        while (m_vsdxXmlHelperR.readElement(element, getNode().getNodeName())) {
            if (ShapeConst.SHAPE.equals(element.getValue())) {
                newShape();
            }
        }
    }

    /**
     * Creates a new shape and adds it to the collection.
     * @throws Exception 
     */
    void newShape() throws Exception {
        Shape newShape = new Shape(getNode());

        ShapeMapperVsdx mapper = new ShapeMapperVsdx(m_ParentShape, index, m_diagram, newShape, getXmlHelperR());
        mapper.load();

        m_shapes.add(newShape);

        if (newShape != null && newShape.getLayout() != null) {
            newShape.getLayout().getRelationships().getUfe().setF(
                ShapeManipulationHelper.replaceSheetIDWithName(newShape,
                    newShape.getLayout().getRelationships().getUfe().getF()));
        }

        ShapeManipulationHelper.combineMasterAndParentShapeName(newShape); // java51015

        index++;
    }

}
