package InterThread_communication;

public class TicketBooking {
    int ticket = 1;
    boolean flag = true;

    synchronized void bookTicket(String name) {
        if (ticket > 0) {
            System.out.println("Ticket booked by " + name);
            ticket--;
        } else {
            System.out.println("No tickets available for " + name);
        }
    }
}
class BookingThread extends Thread{
    TicketBooking t;
    String name;
    public BookingThread(TicketBooking t, String name){
        this.name = name;
        this.t = t;
    }

    @Override
    public void run() {
        t.bookTicket(name);
    }
}
class TicMain{
    public static void main(String[] args){
        TicketBooking t = new TicketBooking();

        BookingThread b = new BookingThread(t,"Deeks");
        BookingThread a = new BookingThread(t,"Siva");

        b.start();
        a.start();
    }
}
