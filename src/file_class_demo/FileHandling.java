package file_class_demo;

import java.io.*;
public class FileHandling {
    public static void main(String[] args) throws Exception{
        File f = new File("C:/Users/deeks/Deeksha-Career/OOP-java");
        /*
        f.setReadOnly();
         //cannot write
        FileOutputStream fos = new FileOutputStream(f);

     */


        String list[] = f.list();
        for(String x: list){
            System.out.println(x);
        }

        System.out.println(f.isDirectory());
        System.out.println(f.exists());
        System.out.println(f.getParent());
        System.out.println(f.getPath());
        System.out.println(f.getCanonicalFile());
        System.out.println(f.getName());
        System.out.println(f.getTotalSpace());

    }
}
