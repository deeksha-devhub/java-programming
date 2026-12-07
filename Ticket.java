package Synchronization;

public class Ticket {
    int ticket = 1;
    synchronized public void booking(String name){
        if(ticket > 0){
            System.out.println("Availabe tickets: "+ticket);
            ticket--;
            System.out.println("Ticked booked by "+name);
        }else{
            System.out.println(name + " sorry, no tickets availabe");
        }
    }
}
class Pers1 extends Thread{
    Ticket t1;
    Pers1(Ticket t1){
        this.t1 = t1;
    }

    @Override
    public void run() {
        t1.booking("Person 1");
    }
}
class Pers2 extends Thread{
    Ticket t2;
    Pers2(Ticket t2){
        this.t2 = t2;
    }

    @Override
    public void run() {
        t2.booking("Person 2");
    }
}
class TicketMain{
    public static void main(String[] args){
        Ticket t = new Ticket();
        Pers1 p1 = new Pers1(t);
        Pers2 p2 = new Pers2(t);
        p1.start();
        p2.start();
    }
}
