import java.lang.reflect.Method;

public class DeprecatedExProcessing {
    public static void ClassProssesing(Class<?> value) {
        for (Method method : value.getDeclaredMethods()) {
            if (method.isAnnotationPresent(DeprecatedEx.class)) {
                DeprecatedEx annotation = method.getAnnotation(DeprecatedEx.class);
                System.out.println("!метод '" + method.getName() + 
                    "' устарел – альтернатива: '" + annotation.message() + "'");
            }
        }   

        if (value.isAnnotationPresent(DeprecatedEx.class)) {
            DeprecatedEx annotation = value.getAnnotation(DeprecatedEx.class);
            System.out.println("!класс '" + value.getSimpleName() + 
                "' устарел – альтернатива: '" + annotation.message() + "'");
        }
    }

    public static void main(String[] args) {
        ClassProssesing(OldClass.class);
    }
}