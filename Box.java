import java.util.ArrayList;
import java.util.List;

class Box<T> {
    private T value;

    public void set(T value) {
        this.value = value;
    }

    public T get() {
        return value;
    }
}

// T must be a Number or a subclass of Number
class NumberBox<T extends Number> {
    private final T value;

    NumberBox(T value) {
        this.value = value;
    }

    public double asDouble() {
        return value.doubleValue();
    }
}

public class GenericsPractical {
    // ? extends Number lets this method read a list of any Number subtype
    static double sum(List<? extends Number> numbers) {
        double total = 0;
        for (Number number : numbers) {
            total += number.doubleValue();
        }
        return total;
    }

    // ? super Integer lets this method add Integers to the list
    static void addSampleNumbers(List<? super Integer> numbers) {
        numbers.add(10);
        numbers.add(20);
    }

    public static void main(String[] args) {
        // Diamond operator: Java infers the type as String
        List<String> names = new ArrayList<>();
        names.add("Asha");
        names.add("Ravi");

        Box<String> box = new Box<>();
        box.set("Java generics");
        System.out.println(box.get());

        NumberBox<Integer> numberBox = new NumberBox<>(25);
        System.out.println("Number as double: " + numberBox.asDouble());

        List<Integer> scores = new ArrayList<>();
        scores.add(80);
        scores.add(90);
        System.out.println("Score total: " + sum(scores));

        List<Object> values = new ArrayList<>();
        addSampleNumbers(values);
        System.out.println("Added values: " + values);
    }
}