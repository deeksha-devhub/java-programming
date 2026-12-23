package file_example;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.FileWriter;
import java.io.IOException;

public class FileWriterExample {

        public static void main(String[] args) throws Exception
        {
            //try with resources (for fos)
            try(FileWriter fw = new FileWriter("C:/Users/deeks/Deeksha-Career/OOP-java/Test.txt")) {

                String str = "Learn seriously";
                fw.write(str);
            }
        }

}
