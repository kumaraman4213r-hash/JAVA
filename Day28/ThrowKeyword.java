public class ThrowKeyword {
    public static void main(String a[]) {
        int i = 20;
        int j = 0;

        try {
            j = 18 / i;
            if (j == 0) {
                throw new ArithmeticException("I dont want to print zero");
            }
        } catch (ArithmeticException e) {
            j = 18 / 1;
            System.out.println("thats the default output " + e);
        } catch (java.lang.Exception e) {
            System.out.println("Something Went wrong.." + e);
        }

        System.out.println(j);
        System.out.println("Bye");
    }
}