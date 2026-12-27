package collections.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class CountOdd {

        public static void main(String[] args){
            ArrayList<Integer> nums = new ArrayList<>(List.of(9,0,10,6,3,2));
            int count = 0;
            for(int n: nums){
                if(n%2 != 0){
                    count++;
                }
            }
            System.out.println(count);
        }

}
