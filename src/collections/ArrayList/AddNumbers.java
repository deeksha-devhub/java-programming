package collections.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class AddNumbers {
    public static void main(String[] args)throws Exception{
        ArrayList<Integer> numbers = new ArrayList<>(List.of(1,2,3,4,5));
        numbers.add(20);
        System.out.println(numbers);
        System.out.println(numbers.size());
        System.out.println(numbers.get(2));

        numbers.set(0,100);
        numbers.set(2,200);
        System.out.println(numbers);

        numbers.remove(2);                 // Removes element at index 2
        numbers.remove(Integer.valueOf(20)); // Removes the value 20
        System.out.println(numbers);
    }
}
