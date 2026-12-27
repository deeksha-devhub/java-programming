package collections.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class FindMaximum {
    public static void main(String[] args){
        ArrayList<Integer> nums = new ArrayList<>(List.of(20,50,10,6,30,26));
        int max = nums.get(0);
        for(int n: nums){
            if(n > max){
                max = n;
            }
        }
        System.out.println("Max: "+max);
    }
}
