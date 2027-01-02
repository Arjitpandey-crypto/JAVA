//leetcode problem :-217

public class num_twice {
    public static boolean containsduplicate(int[] nums){
         for(int i = 0; i<nums.length; i++){
            for(int j = i+1; j<nums.length; j++){
                if(nums[i] == nums[j]){
                return true;
            }
            }
        }
            return false;

    }

    public static void main(String[] args) {
       int nums[] = {1, 2, 3 ,1};
       boolean result = containsduplicate(nums);
       System.out.println(result);
    }}
        
     