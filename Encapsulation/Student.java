public class Student
{
    // Attributes
    // public int id;
    // public int age;
    // public String name;
    // public int nos;
    // private String gf;

    // For perfect encapsulation every attribute should be private and provided public access through methods
    public int id;
    public int age;
    public String name;
    public int nos;
    private String gf;

    public String getName()
    {
        return this.name;
    }

    public int getAge()
    {
        return this.age;
    }

    public void setAge(int a)
    {
        // extra layer of authentication
        if (a > 0 && a <= 100)
            this.age = a;
        return;    
    }

    //Default ctor // Attributes -> garbage value
    public Student(){
        System.out.println("Student default ctor called");
    }

    // Parameterised ctor
    public Student(int id, int age, String name, int nos, String gf)
    {
        System.out.println("Student Parameterised ctor called");
        this.id = id;
        this.age = age;
        this.name = name;
        this.nos = nos;
        this.gf = gf;
    }

    // Copy ctor
    public Student (Student srcobj)    // srcobj is the object from which we are creating a new obj
    {
        System.out.println("Student Copy ctor called");
        this.id = srcobj.id;
        this.age = srcobj.age;
        this.name = srcobj.name;
        this.nos = srcobj.nos;
    }

    // Methods / Behaviour
    public void study()
    {
        System.out.println(name + " is studying.");
    }

    public void sleep()
    {
        System.out.println(name + " is sleeping.");
    }

    public void bunk()
    {
        System.out.println(name + " is bunking.");
    }

    private void gfChatting()
    {
        System.out.println(name + " is chatting with gf.");
    }
}