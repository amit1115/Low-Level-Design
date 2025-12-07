package Transport;

public class Main {
    public static void main(String[] args) {
        Car c = new Car("Cadilac", "869", 4, 4, "Auto");
        c.startEngine();
        c.startAC();
        c.stopEngine();
    }
}
