// Superclass (Parent)
class Vehicle {
    String brand;

    public void honk() {
        System.out.println("Beep, beep!");
    }
}

// Subclass (Child)
class Car extends Vehicle {
    String modelName;
}

// Main class to test the code
public class PracticeInh01 {
    public static void main(String[] args) {
        // Create a Car object
        Car myCar = new Car();

        // Set fields (brand is inherited from Vehicle, modelName is from Car)
        myCar.brand = "Toyota";
        myCar.modelName = "Corolla";

        // Call the inherited method
        myCar.honk();

        // Print both fields
        System.out.println("Brand: " + myCar.brand);
        System.out.println("Model: " + myCar.modelName);
    }
}
