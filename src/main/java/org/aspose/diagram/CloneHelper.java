package org.aspose.diagram;

import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.lang.reflect.InvocationTargetException;

/**
 * Is used to create deep copy of different Cloneable objects.
 */
class CloneHelper {

    /**
     * Finds a declared clone() method on the class or one of its superclasses.
     */
    private static Method findCloneMethod(Class<?> cls) {
        for (Class<?> c = cls; c != null; c = c.getSuperclass()) {
            try {
                return c.getDeclaredMethod("clone");
            } catch (NoSuchMethodException e) {
                // keep searching superclasses
            }
        }
        return null;
    }

    /**
     * Invokes a method clone on the fields that implement Cloneable to create deep copy of the object.
     *
     * @param copy the object to deep‑copy its Cloneable fields
     */
    static void createDeepCopy(Object copy) {
        if (copy == null) {
            return;
        }
        Class<?> clazz = copy.getClass();
        Field[] fields = clazz.getDeclaredFields();

        for (Field field : fields) {
            try {
                field.setAccessible(true);
                Object prop = field.get(copy);
                Object newProp = null;

                if (prop instanceof Cloneable) {
                    // Clone methods may be protected/package-private after
                    // matching the C# internal accessibility.
                    Method cloneMethod = findCloneMethod(prop.getClass());
                    if (cloneMethod != null) {
                        cloneMethod.setAccessible(true);
                        newProp = cloneMethod.invoke(prop);
                    }
                }

                if (newProp != null) {
                    field.set(copy, newProp);
                }
            } catch (IllegalAccessException | InvocationTargetException e) {
                // In case of reflection errors, ignore and continue with other fields
            }
        }
    }
}
