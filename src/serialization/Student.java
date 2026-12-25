package serialization;
//read and write using printStream
import java.io.*;

public class Student {
    int rollNo;
    String name;
    String dept;
}
class write{
    public static void main(String[] args)throws Exception{
        FileOutputStream fos = new FileOutputStream("Student1.txt");
        PrintStream ps = new PrintStream(fos);

        Student s = new Student();
        s.rollNo = 035;
        s.name = "Deeksha";
        s.dept = "CSE";

        ps.println(s.rollNo);
        ps.println(s.name);
        ps.println(s.dept);
    }
}
class Read{
    public static void main(String[] args)throws Exception{
        FileInputStream fis = new FileInputStream("Student1.txt");
        BufferedReader br = new BufferedReader(new InputStreamReader(fis));

        Student s = new Student();
        s.rollNo = Integer.parseInt(br.readLine());
        s.name = br.readLine();
        s.dept = br.readLine();

        System.out.println(s.rollNo+" "+s.name+" "+s.dept);
    }
}
