package Transport;

public class Car extends Vehicle {
    public int noOfDoors;
    public String transmissionType;

    Car(String name, String model, int noOfTyres, int noOfDoors, String transmissionType)
    {
        super(name, model, noOfTyres);       // super should be the first statement in a constructor to call parent's constructor
        this.noOfDoors = noOfDoors;
        this.transmissionType = transmissionType;
    }

    public void startAC()
    {
        System.out.println("AC started of " + name);
    }
}
