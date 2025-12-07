import Models.DefenderEngine;
import Models.IEngine;

public class DefenderFactory implements IVehicleFactory{
    public IEngine createEngine()
    {
        System.out.println("Defender ka engine bana rha hu");
        return new DefenderEngine();
    }
}
