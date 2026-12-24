package byte_Char_demo;

import java.io.FileOutputStream;

public class ByteArrayOutputStream {
    public static void main(String[] args) throws Exception{

        java.io.ByteArrayOutputStream bos = new java.io.ByteArrayOutputStream();
        bos.write('a');
        bos.write('b');
        bos.write('c');
        bos.write('d');


    /*    //to byte array
        byte b[] = bos.toByteArray();
        //for reading and displaying
        for(byte x: b){
            System.out.println((char)x);
        }

     */

        //open test file in folder and see abcd
        bos.writeTo(new FileOutputStream("C:/Users/deeks/Deeksha-Career/OOP-java/Test.txt"));

        bos.close();
    }
}
