import Models.ScorpioNBodyShell;
import Models.ScorpioNEngine;

public class ScorpioN extends Scorpio {
    
    // here this make method is working as a factory method bcoz behind the scene 
    // it is creating a scorpioN engine and body and returning it to caller
    @Override
    public void makeScorpio()
    {
        System.out.println("Creating a Scorpio N...");
        this.engine = new ScorpioNEngine();
        this.bodyShell= new ScorpioNBodyShell();
    }

    public void driveCar()
    {
        makeScorpio();
        System.out.println("I am driving a ScorpioN");
    }
}
