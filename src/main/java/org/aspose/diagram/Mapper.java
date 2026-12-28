package org.aspose.diagram;

/**
 * It is the base class for all mappers.
 */
abstract class Mapper {

    Mapper() {
    }

    /**
     * Load data from XML or binary file.
     */
    abstract void load() throws Exception;

    void save() {
    }
}
