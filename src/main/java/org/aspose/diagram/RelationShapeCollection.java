package org.aspose.diagram;

/**
 * RelationShape collection.
 */
public class RelationShapeCollection extends Collection<RelationShape> {

    /**
     * Remove the relationShape from the collection.
     *
     * @param relationShape the relation shape to remove
     */
    @Override
    public void remove(RelationShape relationShape) {
        getInnerList().remove(relationShape);
    }
}
