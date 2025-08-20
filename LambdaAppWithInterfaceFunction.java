import java.util.function.Function;

// Лямбда для Function
public class LambdaAppWithInterfaceFunction {
    public static void main(String[] args) {
        Function<Integer, String> comparison = c -> {
            if (c > 0)
                return "Положительное число";
            else if (c < 0)
                return "Отрицательное число";
            else return "Ноль";
        };

        System.out.println(comparison.apply(13));
        System.out.println(comparison.apply(-40));
        System.out.println(comparison.apply(0));
    }
}
