public class Practice {
    public static void main(String[] args) {
        int number = 7;
        Integer wrappedNumber = number; // Autoboxing
        int unboxedNumber = wrappedNumber; // Unboxing
        System.out.println("Unboxed number: " + unboxedNumber);

        String textNumber = "12";
        int parsedNumber = Integer.parseInt(textNumber);
        System.out.println("Parsed number multiplied by 2: " + (parsedNumber * 2));

        double decimalNumber = 4.5;
        int convertedNumber = (int) decimalNumber;
        System.out.println("Type-cast number: " + convertedNumber);

        A object = new B(); // Upcasting
        object.show1();

        B downcastObject = (B) object; // Downcasting
        downcastObject.show2();
    }
}
