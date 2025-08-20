import java.util.function.Supplier;
import java.util.Random;

public class LambdaAppWithInterfaceSupler {
    public static void main(String[] args) {
        Supplier<Integer> randomNumber = () -> {
                Random random = new Random();
                return random.nextInt(11);
        };
        
        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());
        System.out.println(randomNumber.get());
    }
}