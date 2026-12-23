package file_example;

import java.io.FileInputStream;

public class FileInputStreamExample {
    public static void main(String[] args) throws Exception{

        //read the data
        try(FileInputStream fis = new FileInputStream("C:/Users/deeks/Deeksha-Career/OOP-java/Test.txt"))
        {

            /*
            //we cannot open know the size of the file, use available()
            byte b[] = new byte[fis.available()];
            //read and store it in byte b[]
            fis.read(b);

            //covert byte to string
            String str = new String(b);
            System.out.println(str);

             */

            /*
            int x;

            do{
                x=fis.read();
                if(x != -1)  //get a box in result because it reaches file end and check the while condition so give this condition
                    System.out.print((char) x);
            }while(x != -1);  //return -1 if it reaches end of the file

            (or)
             */

            int x;
            while((x = fis.read()) != -1){
                System.out.print((char) x);
            }

        }
    }
}
