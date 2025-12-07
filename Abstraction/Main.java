

// abstract class Bird          // old way of doing
// {
//     abstract void fly();
//     abstract void eat();
// }

// class Sparrow extends Bird
// {
//     @Override
//     void fly()
//     {
//         System.out.println( "Sparrow is flying" );
//     }

//     @Override
//     void eat()
//     {
//         System.out.println("Sparrow is eating");
//     }
// }

// class Crow extends Bird
// {
//     @Override
//     void fly()
//     {
//         System.out.println( "Crow is flying" );
//     }

//     @Override
//     void eat()
//     {
//         System.out.println("Crow is eating");
//     }
// }



// Doing the above code with the help of Interface----------------------------------------------------------

interface Bird              // In new java we can use interface to create objects.
{
    void fly();             // no need to add abstract keyword in front of method because it's already
    void eat();
}

class Sparrow implements Bird
{
    @Override
    public void fly()
    {
        System.out.println( "Sparrow is flying" );
    }

    @Override
    public void eat()
    {
        System.out.println("Sparrow is eating");
    }
}

class Crow implements Bird
{
    @Override
    public void fly()
    {
        System.out.println( "Crow is flying" );
    }

    @Override
    public void eat()
    {
        System.out.println("Crow is eating");
    }
}

public class Main {

    public static void doBirdStuff(Bird b)
    {
        b.fly();
        b.eat();
    }

    public static void main(String[] args) {
        doBirdStuff(new Sparrow());
        doBirdStuff(new Crow());
    }
}
