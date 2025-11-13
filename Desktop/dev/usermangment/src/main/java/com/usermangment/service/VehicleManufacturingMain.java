package com.usermangment.service;

interface Engine {

    void design();
}

interface Tire {

    void manufacture();
}

class PetrolEngine implements Engine {

    @Override
    public void design() {
        System.out.println("Petrol Engine design");
    }
}

class ElectricEngine implements Engine {

    @Override
    public void design() {
        System.out.println("Electric Engine design");
    }
}

class PetrolTire implements Tire {

    @Override
    public void manufacture() {
        System.out.println("Petrol Tire manufacturing");
    }
}

class ElectricTire implements Tire {

    @Override
    public void manufacture() {
        System.out.println("Electric Tire manufacturing");
    }
}

interface VehicleFactory {

    Engine designEngine();

    Tire manufactureTire();
}

class PetrolVehicleFactory implements VehicleFactory {

    @Override
    public Engine designEngine() {
        return new PetrolEngine();
    }

    @Override
    public Tire manufactureTire() {
        return new PetrolTire();
    }
}

class ElectricVehicleFactory implements VehicleFactory {

    @Override
    public Engine designEngine() {
        return new ElectricEngine();
    }

    @Override
    public Tire manufactureTire() {
        return new PetrolTire();
    }
}

class VehicleAssembly {
    private Engine engine;
    private Tire tire;

    public VehicleAssembly(Engine engine, Tire tire) {
        this.engine = engine;
        this.tire = tire;
    }
}

public class VehicleManufacturingMain {

    public static void main(String[] args) {

    }
}
