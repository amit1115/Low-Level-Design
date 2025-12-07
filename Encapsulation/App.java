public class App {
    public static void main(String[] args)
    {
        Student A = new Student(1, 23, "Amit", 3, "She");
        System.out.println(A.id);
        System.out.println(A.age);
        System.out.println(A.name);
        System.out.println(A.nos);

        A.bunk();
        A.sleep();
        A.study();

        System.out.println(A.getAge());
    }
}
