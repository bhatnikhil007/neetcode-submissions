class Solution {
    public int[] getConcatenation(int[] nums) {
        if(nums==null){
            return new int[]{};
        }

        int[] ans = new int[2*nums.length];
        for(int i=0;i<nums.length;i++){
                ans[i]=nums[i];
            
                ans[i+nums.length]=nums[i];
            
        }
        return ans;
    }
}