public class ScorpioFactory {
    
    // This method is called Simple Factory Method
    // It is bad bcoz it uses a switch case. If in future we have to add more classes, then the code will be very long and unmaintainable.
    public Scorpio CreateScorpio(char type)
    {
        switch (type) {
            case 'N':
                return new ScorpioN();
            case 'C':
                return new ScorpioClassic();    
            default:
                return new Scorpio();
        }
    }
}
