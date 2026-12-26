public class Practice {
    public static void main(String[] args) {
        int[] numbers = new int[5];

        try {
            int result = 18 / 0;
            System.out.println(result);
        } catch (ArithmeticException e) {
            System.out.println("Cannot divide by zero: " + e.getMessage());
        }

        try {
            int result = 18 / 2;
            if (result == 9) {
                throw new ArithmeticException("The result is not allowed");
            }
        } catch (ArithmeticException e) {
            System.out.println("Custom exception: " + e.getMessage());
        }

        try {
            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Stay within the array limit: " + e.getMessage());
        }

        System.out.println("Bye");
    }
}
