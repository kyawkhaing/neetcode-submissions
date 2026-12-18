//import java.util.HashSet;
//import java.util.Set;

class Solution {
    public boolean hasDuplicate(int[] nums) {
        Set<Integer> intSet= new HashSet<>();

        for(int i=0;i<nums.length;i++){
          if (!intSet.add(nums[i])){
            return true;
          }
        }

        return false;
        
    }
}