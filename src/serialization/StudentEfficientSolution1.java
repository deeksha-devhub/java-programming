package serialization;

import java.io.*;

public class StudentEfficientSolution1 {
    int rollNo;
    String name;
    String dept;
}
/*
class write1{
    public static void main(String[] args) throws Exception{
        FileOutputStream fos = new FileOutputStream("Student1.txt");
        DataOutputStream d = new DataOutputStream(fos);

        Student s = new Student();
        s.rollNo = 035;
        s.name = "Deeksha";
        s.dept = "CSE";

        d.writeInt(s.rollNo);
        d.writeUTF(s.name);
        d.writeUTF(s.dept);
    }
}
*/
class Read1{
    public static void main(String[] args)throws Exception{
        FileInputStream fis = new FileInputStream("Student1.txt");
        DataInputStream di = new DataInputStream(fis);

        Student s = new Student();
        s.rollNo = di.readInt();
        s.name = di.readUTF();
        s.dept = di.readUTF();

        System.out.println(s.rollNo+" "+s.name+" "+s.dept);
    }
}


