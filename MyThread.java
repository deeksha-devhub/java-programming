package threadtest;

class MyThread extends Thread{
    @Override
    public void run() {  //3 run the thread
        int i=0;
        while(true){
            System.out.println(i+"Hello");
            i++;
        }
    }
}
class Test{
    public static void main(String[] args){
        MyThread t = new MyThread(); //1 thread object
        t.start();  //2 start the thread

        int i=0;  //4  main thread continues
        while(true){
            System.out.println(i+"world");
            i++;
        }
    }
}