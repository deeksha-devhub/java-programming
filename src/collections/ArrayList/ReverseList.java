package collections.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class ReverseList {
    public static void main(String[] args){
        ArrayList<Integer> nums = new ArrayList<>(List.of(10,20,30,40,50));

        for(int i=nums.size()-1; i>=0; i--){
            System.out.println(nums.get(i));
        }
    }
}
