class Solution {
    public List<List<Integer>> threeSum(int[] nums) {
        List<List<Integer>> result = new ArrayList<>();
        Arrays.sort(nums);
        System.out.println(Arrays.toString(nums));
        for(int i=0;i<nums.length;i++){

            if(i>0 && nums[i] == nums[i-1]) continue;
             System.out.println(nums[i]);
            int l=i+1,r=nums.length-1;
            while(l<r){
                int threeSum = nums[i]+ nums[l] + nums[r];

                if(threeSum >0 && l<r){
                    r--;
                }else if(threeSum < 0 && l<r){
                    l++;
                }else {
                    result.add( Arrays.asList(nums[i], nums[l] , nums[r]));
                    l++;
                 
                    while(l<r && nums[l] == nums[l-1]){
                        l++;
                    }
                }
                
            }
        }

        return result;
    }
}
