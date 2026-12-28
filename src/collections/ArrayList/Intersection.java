package collections.ArrayList;
import java.util.ArrayList;

public class Intersection {
    public int[] intersection(int[] nums1, int[] nums2) {

        ArrayList<Integer> result = new ArrayList<>();
        for(int i=0; i<nums1.length; i++){
            for(int j=0; j<nums2.length; j++){
                if(nums1[i] == nums2[j] && !result.contains(nums1[i])){
                        result.add(nums1[i]);
                        break;
                }
            }
        }
        /* return result.stream().mapToInt(Integer::int).toArray;
         or
        */
        int arr[] = new int[result.size()];
            for(int i=0; i<result.size(); i++){
                arr[i] = result.get(i);
            }
        return arr;
    }
    public static void main(String[] args){

            Intersection obj = new Intersection();

            int[] nums1 = {1, 2, 3, 3, 5, 4, 3};
            int[] nums2 = {2, 3, 4, 6};

            int[] result = obj.intersection(nums1, nums2);

            System.out.println(java.util.Arrays.toString(result));

    }
}
