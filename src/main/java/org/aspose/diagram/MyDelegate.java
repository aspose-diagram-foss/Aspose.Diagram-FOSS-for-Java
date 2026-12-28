package org.aspose.diagram;

import java.lang.reflect.Method;

/**
 */
class MyDelegate {
    // Private backing fields
    private MethodInfo m_method;
    private Object m_target;

    /**
     * Constructor that mirrors the C# behavior.
     * Uses Java reflection to obtain the method; if not found, m_method is set to null.
     */
    MyDelegate(Object target, String methodName) {
        this.m_target = target;
        try {
            Method javaMethod = target.getClass().getMethod(methodName);
            this.m_method = new MethodInfo(javaMethod);
        } catch (Exception e) {
            Method match = findMethodIgnoreCase(target.getClass(), methodName);
            this.m_method = match != null ? new MethodInfo(match) : null;
        }
    }

    /**
     * Finds a method by case-insensitive name. Operator methods take two doubles,
     * function methods take a single array parameter.
     */
    private static Method findMethodIgnoreCase(Class<?> cls, String methodName) {
        Method twoDouble = null;
        Method oneArray = null;
        // Keeper methods are package-private after matching the C# internal
        // accessibility, so include declared (non-public) methods as well.
        Method[] methods = cls.getDeclaredMethods();
        for (Method m : methods) {
            if (!m.getName().equalsIgnoreCase(methodName)) {
                continue;
            }
            Class<?>[] pt = m.getParameterTypes();
            if (pt.length == 2 && pt[0] == double.class && pt[1] == double.class) {
                twoDouble = m;
            } else if (pt.length == 1 && pt[0].isArray()) {
                oneArray = m;
            }
        }
        return twoDouble != null ? twoDouble : oneArray;
    }

    /**
     * Getter for the MethodInfo property.
     */
    MethodInfo getMethod() {
        return m_method;
    }

    /**
     * Getter for the Target property.
     */
    Object getTarget() {
        return m_target;
    }
}
