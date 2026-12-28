package org.aspose.diagram;

import java.lang.reflect.Field;
import java.lang.reflect.Modifier;

/**
 * Is used for fill F property different values.
 */
class FormulasHelper {

    /**
     * Sets F property in obj and all child objects into String Empty.
     *
     * @param obj the target object
     */
    static void setEmptyFormulas(Object obj) {
        rewriteFormulas(obj, "");
    }

    /**
     * Sets F property in obj and all child objects into String Empty.
     *
     * @param obj the target object
     */
    static void setInheritedFormulas(Object obj) {
        rewriteFormulas(obj, FormulaConst.INH);
    }

    /**
     * Replaces value of F property in obj and all child objects.
     *
     * @param obj      the target object
     * @param newValue the new value for the F property
     */
    static void rewriteFormulas(Object obj, String newValue) {
        if (obj == null) {
            return;
        }
        // Skip processing for Node or Diagram instances (external types)
        if (obj instanceof Node || obj instanceof Diagram) {
            return;
        }

        Field[] fields = getAllFields(obj.getClass());
        for (Field field : fields) {
            // Skip static fields
            if (Modifier.isStatic(field.getModifiers())) {
                continue;
            }

            field.setAccessible(true);
            Class<?> type = field.getType();

            // Recursively process child objects if the field's type itself has fields
            try {
                Object value = field.get(obj);
                if (value != null) {
                    Field[] innerFields = getAllFields(type);
                    if (innerFields.length > 0) {
                        rewriteFormulas(value, newValue);
                    }
                }
            } catch (IllegalAccessException e) {
                // If we cannot read the field, skip it
                continue;
            }

            // If the field is the F property, set the new value.
            if ("F".equals(field.getName()) || "m_F".equals(field.getName())) {
                try {
                    field.set(obj, newValue);
                } catch (IllegalAccessException e) {
                    // ignore failures to set the field
                }
            }
        }
    }

    /**
     * Collects all non-static instance fields declared by the class and its
     * superclasses (excluding Object).
     */
    private static Field[] getAllFields(Class<?> cls) {
        java.util.List<Field> list = new java.util.ArrayList<Field>();
        for (Class<?> c = cls; c != null && c != Object.class; c = c.getSuperclass()) {
            for (Field f : c.getDeclaredFields()) {
                list.add(f);
            }
        }
        return list.toArray(new Field[list.size()]);
    }
}
