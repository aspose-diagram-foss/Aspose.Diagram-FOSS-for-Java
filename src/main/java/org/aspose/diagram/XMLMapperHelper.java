package org.aspose.diagram;

/**
 * It is base help class to read double, bool and etc. values.
 */
abstract class XMLMapperHelper extends XMLMapper {

    /**
     * Public constructor that forwards parameters to the base class.
     */
    XMLMapperHelper(Node node, XMLHelper xmlHelper) {
        super(node, xmlHelper);
    }

    /**
     * Converts a double to its string representation using invariant culture,
     * matching .NET double.ToString(CultureInfo.InvariantCulture) "G" format.
     */
    static String cvtToString(double d) {
        return MiscUtils.doubleToString(d);
    }

    /**
     * Converts an int to its string representation using invariant culture.
     */
    static String cvtToString(int i) {
        return Integer.toString(i);
    }

    /**
     * Converts a long to its string representation using invariant culture.
     */
    static String cvtToString(long f) {
        return Long.toString(f);
    }
}
