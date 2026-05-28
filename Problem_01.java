import java.util.HashMap;
import java.util.Map;

class Problem_01 {
    public static int[] twoSum(int[] nums, int target) {
        Map<Integer,Integer> map= new HashMap<>();

    for(int i=0; i<nums.length; i++){

    
        int complement= target - nums[i];

        if(map.containsKey(complement)){
            return new int[]{map.get(complement),i};
        }
        map.put(nums[i],i);
    }
    return new int[]{};
}

public static void main(String[] args) {
    int[] nums={1,3,6,2,8};
    int target=5;
    int arr[]=twoSum(nums, target);
    for(int i=0; i<arr.length; i++){
        System.out.print(arr[i]+",");
    }
 
}
}
