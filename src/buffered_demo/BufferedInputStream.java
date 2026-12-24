package buffered_demo;

import java.io.FileInputStream;

public class BufferedInputStream {  //for bytes
    public static void main(String[] args) throws Exception{
        FileInputStream fis = new FileInputStream("C:/Users/deeks/Deeksha-Career/OOP-java/Test.txt");
        java.io.BufferedInputStream bis = new java.io.BufferedInputStream(fis); //connected to fis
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

    }

}
