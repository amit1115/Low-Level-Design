// package Creational Design Patterns.MyCode.Abstract Factory;

import java.util.ArrayList;
import java.util.Collection;

public class Main {
    public static void main(String[] args) {
        // ScorpioN obj = new ScorpioN();
        // obj.driveCar();

        // ScorpioClassic obj2 = new ScorpioClassic();
        // obj2.driveCar();

        //Simple factory
        // ScorpioFactory factory = new ScorpioFactory();
        // Scorpio car1 = factory.CreateScorpio('C');
        // car1.driveCar();

        Collection<Scorpio> list = new ArrayList<>();
        Scorpio car1 = new ScorpioN();
        Scorpio car2 = new ScorpioClassic();
        list.add(car1);
        list.add(car2);

        for(Scorpio car : list)
        {
            car.driveCar();
        }
        
    }
}
