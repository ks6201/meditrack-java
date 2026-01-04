package org.example.Libs;

public class Utils {

    public static <T> void copyNonNullFields(T source, T target) {
        @SuppressWarnings("null")
        Class<?> clazz = source.getClass();

        while (clazz != Object.class) {
            for (var field : clazz.getDeclaredFields()) {
                field.setAccessible(true);
                try {
                    Object value = field.get(source);
                    if (value != null) {
                        field.set(target, value);
                    }
                } catch (IllegalAccessException e) {
                    throw new RuntimeException(e);
                }
            }
            clazz = clazz.getSuperclass(); // include Person fields
        }
    }
}
