package Synchronization;

public class Printer {
    synchronized public void printDoc(String name){
        System.out.println(name + " is printing");
        System.out.println(name + "'s document printed successfully");
    }
}
class Anitha extends Thread{
    Printer p1;
    public Anitha(Printer p1){
        this.p1 = p1;
    }

    @Override
    public void run() {
        p1.printDoc("Anitha");
    }
}
class Banu extends Thread{
    Printer p2;
    public Banu(Printer p2){
        this.p2 = p2;
    }

    @Override
    public void run() {
        p2.printDoc("Banu");
    }
}
class PrinterDemo{
    public static void main(String[] args){
        Printer p = new Printer();
        Anitha a = new Anitha(p);
        Banu b = new Banu(p);

        a.start();
        b.start();
    }
}
