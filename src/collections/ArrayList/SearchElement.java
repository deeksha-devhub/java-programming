package collections.ArrayList;

import java.util.ArrayList;
import java.util.List;

public class SearchElement {
    public static void main(String[] args){
        ArrayList<Integer> nums = new ArrayList<>(List.of(9,0,10,6,3,2));
        int key = 6;
        boolean result = false;
        for(int i=0; i<nums.size(); i++){
            if(nums.get(i) == key){
                result = true;
                break;
            }else{
                result = false;
            }
        }
        System.out.print(result);
    }
}
