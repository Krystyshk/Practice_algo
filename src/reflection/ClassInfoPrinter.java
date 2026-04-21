import java.lang.reflect.Field;
import java.lang.reflect.Method;
import java.util.Arrays;

public class ClassInfoPrinter {

    public static void print(Class<?> clazz) {
        System.out.println("Class name: " + clazz.getName());

        System.out.println("Superclass: " + clazz.getSuperclass());

        System.out.println("Interfaces: " + Arrays.toString(clazz.getInterfaces()));

        Field[] fields = clazz.getDeclaredFields();
        System.out.println("Declared fields:");
        for (Field field : fields) {
            System.out.println(" - " + field);
        }

        Method[] methods = clazz.getDeclaredMethods();
        System.out.println("Declared methods:");
        for (Method method : methods) {
            System.out.println(" - " + method);
        }
    }
}
