
class Vehicle {
    public Vehicle() {
        System.out.println("Vehicle constructor called.");
    }

    public void start() {
        System.out.println("The vehicle is starting...");
    }
}


class Car extends Vehicle {
    public Car() {
        System.out.println("Car constructor called.");
    }

    public void honk() {
        System.out.println("The car honks: Beep beep!");
    }
}


class Bike extends Vehicle {
    public Bike() {
        System.out.println("Bike constructor called.");
    }

    public void ringBell() {
        System.out.println("The bike rings its bell: Ring ring!");
    }
}

public class VehicleDemo {
    public static void main(String[] args) {
        
        new Car().start();
        new Car().honk();

        System.out.println(); // Blank line for readability

       
        Bike myBike = new Bike();
        myBike.start();
        myBike.ringBell();
    }
}