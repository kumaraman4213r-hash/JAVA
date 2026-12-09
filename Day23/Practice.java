abstract class Vehicle {
    public abstract void drive();

    public void playMusic() {
        System.out.println("Playing music");
    }
}

class GWagon extends Vehicle {
    @Override
    public void drive() {
        System.out.println("Driving a G Wagon");
    }

    static class Engine {
        public void start() {
            System.out.println("Engine started");
        }
    }
}

public class Practice {
    public static void main(String[] args) {
        GWagon.Engine engine = new GWagon.Engine();
        engine.start();

        Vehicle vehicle = new GWagon();
        vehicle.drive();
        vehicle.playMusic();

        Vehicle anonymousVehicle = new Vehicle() {
            @Override
            public void drive() {
                System.out.println("Driving an anonymous vehicle");
            }
        };
        anonymousVehicle.drive();
        anonymousVehicle.playMusic();
    }
}
