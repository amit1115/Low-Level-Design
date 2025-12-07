import Models.IBodyShell;
import Models.IEngine;
import Models.ScorpioBodyShell;
import Models.ScorpioEngine;

public class Scorpio {
    
    IEngine engine;
    IBodyShell bodyShell; 

    // here this make method is working as a factory method bcoz behind the scene 
    // it is creating a scorpio engine and body and returning it to caller
    public void makeScorpio()
    {
        System.out.println("Creating a Scorpio...");
        this.engine = new ScorpioEngine();
        this.bodyShell = new ScorpioBodyShell();
    }

    public void driveCar()
    {
        makeScorpio();
        System.out.println("I am driving a Scorpio");
    }
}
