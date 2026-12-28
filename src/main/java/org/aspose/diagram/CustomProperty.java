package org.aspose.diagram;

import java.util.UUID;

/**
 * Represents a custom property identified by a GUID.
 */
class CustomProperty {
    private UUID mPropertyGuid;
    private byte[] mData;

    UUID getPropertyGuid() {
        return mPropertyGuid;
    }

    void setPropertyGuid(UUID value) {
        mPropertyGuid = value;
    }

    byte[] getData() {
        return mData;
    }

    void setData(byte[] value) {
        mData = value;
    }

    CustomProperty(UUID propertyGuid, byte[] data) {
        setPropertyGuid(propertyGuid);
        setData(data);
    }
}
