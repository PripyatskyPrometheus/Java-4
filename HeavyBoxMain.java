import java.util.function.Consumer;

// Лямбда выражение для HeavyBox

public class HeavyBoxMain {
    public static void main(String[] args) {
        
        
        Consumer<HeavyBox> ship = box -> System.out.println("Отгрузили ящик с весом " + box.getWeightBox() + " кг.");

        Consumer<HeavyBox> send = box -> System.out.println("Отправили ящик с весом " + box.getWeightBox() + ".");

        Consumer<HeavyBox> combinedAction  = ship.andThen(send);

        HeavyBox box = new HeavyBox(600);

        combinedAction.accept(box);
    }
}

class HeavyBox {
    private int weightBox;

    HeavyBox(int weightBox) {
        this.weightBox = weightBox;
    }

    int getWeightBox() {
        return weightBox;
    }
}