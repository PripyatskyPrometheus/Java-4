// В это файле содержится самое первое задание 
//для Лямбда-выражений с использованием визуального интерфейса Printable
public class LambdaPrintable { 
    public static void main(String[] args) {
        Printable example;
        example = () -> System.out.println("Лямда-выражение с функциональным интерфейсом Printable работают исправно");
        example.print();
    }
} 

interface Printable {
    void print();
}