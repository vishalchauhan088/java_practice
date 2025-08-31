/*
Advanced: Generic casting utility method.
Generalized concept: Generics allow type-safe casting, but unchecked casts may still throw exceptions.
*/

public class AdvancedGenericCasting {
    @SuppressWarnings("unchecked")
    public static <T> T cast(Object obj, Class<T> clazz) {
        if (clazz.isInstance(obj)) {
            return (T) obj;
        } else {
            throw new ClassCastException("Cannot cast " + obj.getClass() + " to " + clazz.getName());
        }
    }

    public static void main(String[] args) {
        Object s = "Java";
        String str = cast(s, String.class);
        System.out.println("Generic cast: " + str);
    }
}