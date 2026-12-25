package serialization;

import java.io.*;

public class StudentserializatbleSolution2 implements Serializable {
    int rollNo;
    String name;
    String dept;
    public StudentserializatbleSolution2(){

    }
}
/*
class write2{
    public static void main(String[] args)throws Exception{
        FileOutputStream fos = new FileOutputStream("student2.txt");
        ObjectOutputStream oos = new ObjectOutputStream(fos);

        StudentserializatbleSolution2 s = new StudentserializatbleSolution2();
        s.rollNo = 036;
        s.name = "Siva";
        s.dept = "CSE";

        oos.writeObject(s);
    }
}

 */
class read2{
public static void main(String[] args)throws Exception{
    FileInputStream fis = new FileInputStream("src/serialization/student2.txt");
    ObjectInputStream ois = new ObjectInputStream(fis);

    StudentserializatbleSolution2 s;
    s = (StudentserializatbleSolution2) ois.readObject();

    System.out.println(s.rollNo+" "+s.name+" "+s.dept);
}
}
