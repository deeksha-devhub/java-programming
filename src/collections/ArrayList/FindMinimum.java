package collections.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class FindMinimum {
    public static void main(String[] args){
        ArrayList<Integer> nums = new ArrayList<>(List.of(20,50,10,-6,-30,26));
        int min = nums.get(0);
        for(int n: nums){
            if(n < min){
                min = n;
            }
        }
        System.out.println("Max: "+min);
    }
}
