package file_example;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.SequenceInputStream;

public class CopyingFile {
    public static void main(String[] args) throws Exception{
        //suggestion: use try catch instead of throwing exception

        /*FileInputStream fis = new FileInputStream("src/file_example/source1.txt");
        FileOutputStream fos = new FileOutputStream("src/file_example/source2.txt");
         */
        FileInputStream fis1 = new FileInputStream("src/file_example/source1.txt");
        FileInputStream fis2 = new FileInputStream("src/file_example/source2.txt");
        FileOutputStream fos = new FileOutputStream("src/file_example/Destination.txt");
        SequenceInputStream sis = new SequenceInputStream(fis1,fis2);

        int b;
        while((b = sis.read())!= -1){
            fos.write(b);
        }

        sis.close();
        fis1.close();
        fis2.close();
        fos.close();
    }
}
