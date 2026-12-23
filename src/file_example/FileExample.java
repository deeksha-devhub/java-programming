package file_example;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

public class FileExample {
    public static void main(String[] args){

        try {
               //sugestion: try with resources -> next program
                FileOutputStream fos = new FileOutputStream("C:/Users/deeks/Deeksha-Career/OOP-java/Test.txt");

                //inside the file, I wrote some string
                String str = "Learn Java programming";

            try {
                /* 1.going to write all the bytes one by one in file using loop
                //array of bytes
                byte[] b = str.getBytes();
                for(byte x: b){
                    fos.write(x);
                }
                */

                /*2.for printing (java programming) only

                byte[] b = str.getBytes();
                fos.write(b, 6,str.length()-6);
                */

                /* 3.
                //getbytes() gives array of string
                fos.write(str.getBytes());
                */

                fos.close();//close the file(resource)

            } catch (IOException e) {
                System.out.println(e);
            }

        } catch (FileNotFoundException e) {
            System.out.println(e);
        }
    }
}
