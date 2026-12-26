class Solution {
    public int[] getConcatenation(int[] nums) {
        if(nums==null){
            return new int[]{};
        }

        int[] ans = new int[2*nums.length];
        for(int i=0;i<ans.length;i++){
            if(i<nums.length){
                ans[i]=nums[i];
            }
            else{
                ans[i]=nums[i-nums.length];
            }
        }
        return ans;
    }
}