package threadtest;

class Daemon extends Thread {
    @Override
    public void run() {
        super.run();
        int count = 0;
        while(true){
            System.out.println(count++);
        }
    }
}
class DaemonTest{
    public static void main(String[] args) throws Exception{
        Daemon d = new Daemon(); //terminates when main thread terminates
        d.setDaemon(true);
        d.start();
        try{
            Thread.sleep(10); //main thread sleeping using this time run methods prints values
        }catch (Exception e){
            System.out.println(e);
        }
        Thread mainThread = Thread.currentThread(); //main thread combines with other thread using join
        mainThread.join(); //it should wait other thread to complete it's work even daemon is present
    }
}
