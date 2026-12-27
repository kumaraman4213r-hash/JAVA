@FunctionalInterface
interface Greeting {
    void show();
}

@FunctionalInterface
interface Calculator {
    int add(int first, int second);
}

public class practice {
    public static void main(String[] args) {
        Greeting greeting = () -> {
            System.out.println("In show");
        };

        Calculator calculator = (first, second) -> first + second;

        greeting.show();
        int result = calculator.add(5, 4);
        System.out.println(result);
    }
}
