// Practice: final variable, final method, and final class
class Calc {
    public final void show() {
        System.out.println("This method cannot be overridden");
    }

    public void add(int a, int b) {
        System.out.println("Sum: " + (a + b));
    }
}

class AdvCalc extends Calc {
    // The show() method is final and cannot be overridden here.
}

final class FinalClassExample {
    public void display() {
        System.out.println("This class cannot be extended");
    }
}

public class Practice {
    public static void main(String[] args) {
        final int number = 10;
        System.out.println("Final variable: " + number);

        AdvCalc obj = new AdvCalc();
        obj.show();
        obj.add(5, 7);

        FinalClassExample example = new FinalClassExample();
        example.display();
    }
}