package Synchronization;

public class BankAccount {
    synchronized public void deposit(int amt){
        System.out.println(Thread.currentThread().getName() + " is deposting "+amt);
        System.out.println("Deposit sucessful: "+amt);
    }
}

class Person1 extends Thread{
    BankAccount p1;
    Person1(BankAccount p1){
        this.p1 = p1;
    }

    @Override
    public void run() {
        p1.deposit(1000);
    }
}

class Person2 extends Thread{
    BankAccount p2;
    Person2(BankAccount p2){
        this.p2 = p2;
    }

    @Override
    public void run() {
        p2.deposit(600);
    }
}
class AccountMain{
    public static void main(String[] args){
        BankAccount b = new BankAccount();

        Person1 p1 = new Person1(b);
        Person2 p2 = new Person2(b);
        p1.start();
        p2.start();

    }
}

