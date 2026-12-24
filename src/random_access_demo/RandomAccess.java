package random_access_demo;

import java.io.RandomAccessFile;
public class RandomAccess {
    public static void main(String[] args) throws Exception{                                                //also  r or w
        RandomAccessFile rf = new RandomAccessFile("C:/Users/deeks/Deeksha-Career/OOP-java/Data.txt","rw");

        //reading three bytes from Data.txt contains ABCDEFGHIJ
        System.out.print((char) rf.read());
        System.out.print((char) rf.read());
        System.out.print((char) rf.read()); //now file pointer D
        rf.write('d'); //D -> d  (i.e)ABCdEFGHIJ //just writing
        System.out.print((char) rf.read()); //now reading E

        //skip 3 bytes
        rf.skipBytes(3);
        System.out.print((char) rf.read()); //now I (FGH skipped)

        //move to required index
        rf.seek(3);
        System.out.println((char) rf.read());  //print d ( next current filePointer on E)

        System.out.println(rf.getFilePointer()); //current filePointer at index 4

        //move from current filePointer to after 2 place
        rf.seek(rf.getFilePointer() + 2);
        System.out.println(rf.getFilePointer());

        //move from current filePointer to before 2 place
        rf.seek(rf.getFilePointer() - 2);
        System.out.println(rf.getFilePointer());
    }
}
