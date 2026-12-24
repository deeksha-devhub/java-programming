package buffered_demo;

import java.io.FileInputStream;
import java.io.FileReader;

public class BufferedReader {  //bufferReader used for characters
    public static void main(String[] args) throws Exception{
        FileReader fis = new FileReader("C:/Users/deeks/Deeksha-Career/OOP-java/Test.txt");
        java.io.BufferedReader bis = new java.io.BufferedReader(fis); //connected to fis
        //can read from both these
    /*
        int x;
        while((x = bis.read()) != -1) {
            System.out.print((char) x);
        }
    */

    /*    System.out.println("File "+fis.markSupported()); //false, file can move only in forward
          System.out.println("Buffer "+bis.markSupported()); //true

     */
        System.out.print((char)bis.read());
        System.out.print((char)bis.read());
        System.out.print((char)bis.read());
        bis.mark(10);
        System.out.print((char)bis.read());
        System.out.print((char)bis.read());
        bis.reset();
        System.out.print((char)bis.read());
        System.out.print((char)bis.read());

        System.out.println(" String "+bis.readLine()); //not in buffered input stream
    }
}
