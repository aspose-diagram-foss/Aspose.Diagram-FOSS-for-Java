package org.aspose.diagram;

/**
 * Monitor for interruption requests in all time-consuming operations.
 */
public abstract class AbstractInterruptMonitor {
    /**
     * Indicates whether interruption is requested for current operation.
     * If true then current operation will be interrupted.
     *
     * @return true if interruption is requested, otherwise false
     */
    public abstract boolean isInterruptionRequested();

    void checkInterrupt() {
        if (isInterruptionRequested()) {
            throw new DiagramException("Interrupted by user");
        }
    }
}
