class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] result= new int[nums.length];

        int prefix = 1,suffix=1;

        // [1,2,3,4]
        for(int i=0;i< nums.length; i++){
           result[i]= prefix;
           prefix *= nums[i];
        }   

        for(int j= nums.length-1;j>-1;j--){
            result[j]*= suffix;
            suffix *= nums[j];
        }

        return result;
    }
}  
