package collections.ArrayList;

import java.util.ArrayList;

public class StudentMark {
    public static void main(String[] args){
        ArrayList<Integer> marks = new ArrayList<>();
        marks.add(80);
        marks.add(90);
        marks.add(79);

        System.out.println(marks);
        System.out.println(marks.size());
    }
}
