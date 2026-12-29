public class ExampleThrows {

    static void checkAge(int age) throws java.lang.Exception {
        if (age < 18) {
            throw new java.lang.Exception("Age must be 18 or older");
        }

        System.out.println("Access granted");
    }

    public static void main(String[] args) {
        try {
            checkAge(20);
        } catch (java.lang.Exception exception) {
            System.out.println(exception.getMessage());
        }
    }
}
