package threadtest;

public class Constructors implements Runnable{
    @Override
    public void run() {
        System.out.println("Hello");
    }

    public Constructors(String name){
        super();
    }
}
class Demo{
    public static void main(String[] args){
        Constructors c = new Constructors("My Thread 1");
        Thread t = new Thread(c);
        t.start();
        System.out.println(t.getName());
    }
}
