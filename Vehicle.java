package task_05;
interface ElectricSystem {
    default void status()
    {
        System.out.println("Electric system has been activated.");
    }
}

interface GPSSystem {
    default void status()
    {
        System.out.println("GPS system has been activated.");
    }
}

abstract class Vehicle {
    abstract void start();
}

class SmartVehicle extends Vehicle implements ElectricSystem, GPSSystem {

    public void start() {
        System.out.println("Vehicle started with the push button.");
    }

    // Resolving the conflict
    public void status() {
        ElectricSystem.super.status();
        GPSSystem.super.status();
    }

    // Inner class
    class Engine {
        void run() {
            System.out.println("Engine is running.");
        }
    }
}

class Main
{
    public static void main(String[] args)
    {
        SmartVehicle v = new SmartVehicle();
        v.start();
        v.status();
        // Accessing the inner class
        SmartVehicle.Engine e = v.new Engine();
        e.run();
    }
}
