package InterThread_communication;

public class Product {
    int value = 0;
    boolean flag = true;
    synchronized public void set(int v){
        while(!flag){  //flag != true
            try{
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        value = v;
        flag = false;
        notify();
    }

    synchronized public int get(){
        int x = 0;
        while(flag){  //flag != false
            try{
                wait();
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        }
        x = value;
        flag = true;
        notify();
        return x;
    }
}


class Producer extends Thread{
    Product p;
    Producer(Product p){
        this.p = p;
    }

    @Override
    public void run() {
        int i = 0;
        while(i<11){
            p.set(i);
            System.out.println("Producer: " + i);
            i++;
        }
    }
}
class Consumer extends Thread{
    Product c;
    Consumer(Product c){
        this.c = c;
    }

    @Override
    public void run() {
        int j = 0;
        while(j<11){
            int x = c.get();
            System.out.println("Consumer: " + x);
            j++;
        }
    }
}
class InterProcess{
    public static void main(String[] args){
        Product p = new Product();

        Producer p1 = new Producer(p);
        Consumer c = new Consumer(p);
        p1.start();
        c.start();
    }
}