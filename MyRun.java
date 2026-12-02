package threadtest;

class MyRun implements Runnable {

    @Override
    public void run() {
    }
}
class ThreadTest {
    public static void main(String[] args) throws Exception{
                            //object of runnable
        Thread t = new Thread(new MyRun(), "My Name");


    }
}