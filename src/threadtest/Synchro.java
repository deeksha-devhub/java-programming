package threadtest;

class Synchro {
    synchronized void display(String str){
        for(int i=0; i<str.length(); i++){
            System.out.print(str.charAt(i));
        }
    }
}
class MyThread1 extends Thread{
    Synchro s;
     MyThread1(Synchro data){
        s = data;
    }
    public void run(){
        s.display("Hello World");
    }
}
class MyThread2 extends Thread{
    Synchro s;
    MyThread2(Synchro data){
        s = data;
    }
    public void run(){
        s.display("Welcome");
    }
}
class Synchronization {
    public static void main(String[] args){
        Synchro s = new Synchro();
        MyThread1 t1 = new MyThread1(s);
        MyThread2 t2 = new MyThread2(s);
        t1.start();
        t2.start();
    }
}
