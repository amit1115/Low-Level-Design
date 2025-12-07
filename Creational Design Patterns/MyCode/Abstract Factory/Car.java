import Models.IEngine;

public class Car {
    IEngine Engine;
    IVehicleFactory carFactory;

    Car(IVehicleFactory factory) {
        this.carFactory = factory;
    }

    public void createCar()
    {
        Engine = carFactory.createEngine();
        System.out.println("Car created");
    }

}

