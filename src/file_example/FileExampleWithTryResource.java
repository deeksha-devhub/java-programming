package file_example;

import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

public class FileExampleWithTryResource {
    public static void main(String[] args) throws Exception
    {
            //try with resources (for fos)
            try{
                FileOutputStream fos = new FileOutputStream("C:/Users/deeks/Deeksha-Career/OOP-java/Test.txt");
                String str = "Learn Java programming";
                byte b[] = str.getBytes();
                fos.write(b);
            }catch (Exception e) {
                throw new RuntimeException(e);
            }
    }
}
