package threadtest;

class MyRunnable implements Runnable{

    @Override
    public void run() {
        int i=0;
        while(true){
            System.out.println(i+"Hello");
            i++;
        }
    }
    public static void main(String[] args){
        MyRunnable m = new MyRunnable();
        Thread t = new Thread(m);
        t.start();

        int i=0;
        while(true) {
            System.out.println(i + "world");
            i++;
        }
    }
}
