package pipped_demo;

import java.io.*;

class Producer extends Thread{ //created Producer class
    OutputStream os;
    public Producer(OutputStream o){ //constructor taking outputstream as a parameter
        os = o;
    }
    //to achieving multithreading override run()
    public void run(){
        int count = 1;
        while(true){
            //handling exception
            try {
                os.write(count); //write numbers
                os.flush();//make sure it is sent on other side,better to use it
                System.out.println("Producer "+count); //return by producer on outputstream (display numbers)
                //sending out on output stream

                try{                                    // or  just count++
                    Thread.sleep(10);             //here sleep, instead of synchronization
                    count++;
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }


            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
class Consumer extends Thread{ //created Producer class
    //receive the content from outputStream
    InputStream is;
    public Consumer(InputStream i){ //constructor taking inputstream as a parameter
        is = i;
    }
    //to achieving multithreading override run()
    public void run(){
        int x;
        while(true){
            //handling exception
            try {
                x = is.read(); //read and store it in x
                System.out.println("Consumer "+x); //print what it has consumed
                System.out.flush(); //System.out also an output stream , it is better to flush()

                try{                                    //after flush, wait
                    Thread.sleep(10);             //here sleep, instead of synchronization
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }

            }
            catch (IOException e) {
                throw new RuntimeException(e);
            }
        }
    }
}
public class PipedDemo {
    public static void main(String[] args) throws Exception{
        //main created two pipes, 1 given to producer & another to consumer
        PipedInputStream pis = new PipedInputStream(); //pipe for producer
        PipedOutputStream pos = new PipedOutputStream(); //pipe for consumer

        //object of pos (producer)
        Producer p = new Producer(pos); //pass outputStream as parameter
        //object of pis (consumer)
        Consumer c = new Consumer(pis); //pass inputStream as a parameter

        //connecting two pipes, passes the output from producer to consumer
        pis.connect(pos);//handle exception

        //start the producer and consumer
        p.start();
        c.start();

        //synchronization required to make consumer receive when producer produced at a time,
        // instead make thread sleep in producer class
    }
}
