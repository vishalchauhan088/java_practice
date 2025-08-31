/*
Advanced: Create object using reflection.
Generalized concept: Reflection allows dynamic object creation, useful for frameworks and libraries.
*/

public class AdvancedReflectionObjectCreation {
    public static void main(String[] args) throws Exception {
        Class<?> clazz = Class.forName("ClassDefinitionBasic");
        Object obj = clazz.getDeclaredConstructor().newInstance();
        System.out.println("Object created via reflection: " + obj.getClass().getSimpleName());
    }
}