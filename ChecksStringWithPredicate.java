import java.util.function.Predicate;

// Проверка пустой строки и проверка строки
public class ChecksStringWithPredicate {
    public static void main(String[] args) {
        Predicate<String> isNull = s -> s != null;

        System.out.println(isNull.test("Проверка строки на null"));
        System.out.println(isNull.test(null));

        System.out.println("\n\n");

        Predicate<String> notEmpty = s -> !s.isEmpty();

        System.out.println(notEmpty.test("Проверка строки на пустоту"));
        System.out.println(notEmpty.test(""));

        System.out.println("\n\n");

        Predicate<String> universal = isNull.and(notEmpty);

        System.out.println(universal.test("Проверка строки на пустоту и null"));
        System.out.println(universal.test(""));
        System.out.println(universal.test(null));

        System.out.println("\n\n");

        Predicate<String> letters = s -> (s.startsWith("J") || s.startsWith("N")) && s.endsWith("A");

        System.out.println(letters.test("JAVA"));
        System.out.println(letters.test("NETFLIX"));
        System.out.println(letters.test("Python"));
        System.out.println(letters.test("JAVA"));
        System.out.println(letters.test("HOLLYWOOD"));
    }
}
