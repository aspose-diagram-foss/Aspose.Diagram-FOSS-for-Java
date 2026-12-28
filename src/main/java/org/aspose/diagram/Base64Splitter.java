package org.aspose.diagram;

import java.util.Base64;
import java.util.Arrays;

/**
 * We need this class because we sometimes need to write different line breaks
 * to match what MS Word is writing. Yet .NET only allows one type of line breaks in the Convert class.
 */
class Base64Splitter {

    private final String mBase64Data;
    private int mCurPos;

    static final int LINE_LENGTH = 76;

    /**
     * We need this class because we sometimes need to write different line breaks to match what MS Word is writing. Yet .NET only allows one type of line breaks in the Convert class.
     */
    Base64Splitter(byte[] data, int index, int count) {
        byte[] sub = Arrays.copyOfRange(data, index, index + count);
        this.mBase64Data = Base64.getEncoder().encodeToString(sub);
    }

    String getNext() {
        int length = Math.min(LINE_LENGTH, mBase64Data.length() - mCurPos);
        String result = mBase64Data.substring(mCurPos, mCurPos + length);
        mCurPos += length;
        return result;
    }

    boolean isEof() {
        return mCurPos >= mBase64Data.length();
    }
}
