package org.aspose.diagram;

/**
 * This class is wrapper for working with XML.
 * It encapsulates XML libraries we use.
 */
abstract class VsdxXmlHelper implements AutoCloseable {

    abstract void dispose();

    @Override
    abstract public void close() throws Exception;
}
