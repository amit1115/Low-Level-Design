import Models.ScorpioClassicBodyShell;
import Models.ScorpioClassicEngine;

public class ScorpioClassic extends Scorpio{

    // here this make method is working as a factory method bcoz behind 
    // the scene it is creating a scorpio classic engine and body and returning it to caller
    @Override
    public void makeScorpio()
    {
        System.out.println("Creating a Scorpio Classic...");
        this.engine = new ScorpioClassicEngine();
        this.bodyShell= new ScorpioClassicBodyShell();
    }

    public void driveCar()
    {
        makeScorpio();
        System.out.println("I am driving a Scorpio Classic");
    }
}
