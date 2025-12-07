public class Main {
    public static void main(String[] args) {
        // compile time polymorphism
        // Calculator c = new Calculator();
        // System.out.println(c.add(2, 5));
        // System.out.println(c.add(8,2,4));
        // System.out.println(c.add(63, 81, 32, 11.11));


        // Runtime polymorphism
        // Circle c = new Circle();
        // c .draw();
        // Rectangle r = new Rectangle();
        // r.draw();

        // upcasting
        Circle c = new Circle();
        doDrawingSuff(c);
        Rectangle r = new Rectangle();
        doDrawingSuff(r);
        //Shape s = new Shape();
        //doDrawingSuff(s);

        // or we can write it like this
        Shape s = new Circle();
        s.draw();
    }

    public static void doDrawingSuff(Shape s)
    {
        s.draw();   // polymorphic
    }
}
