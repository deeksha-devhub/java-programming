package collections.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class RemoveEvenNums {
    public static void main(String[] args){
        ArrayList<Integer> nums = new ArrayList<>(List.of(1,20,3,40,5,60));

        for (int i = nums.size() - 1; i >= 0; i--) {
            if (nums.get(i) % 2 == 0) {
                nums.remove(i);
            }
        }

        System.out.println(nums);

    }
}
