package com.Klu;

class Vehicle {
    public void start() {
        System.out.println("Vehicle engine started");
    }
}

class Car extends Vehicle {
    public void accelerate() {
        System.out.println("Car is accelerating");
    }
}

class ElectricCar extends Car {
    public void charge() {
        System.out.println("ElectricCar is charging");
    }
}

public class Car482 {
    public static void main(String[] args) {
        ElectricCar electricCar = new ElectricCar();

        electricCar.start();
        electricCar.accelerate();
        electricCar.charge();
    }
}
