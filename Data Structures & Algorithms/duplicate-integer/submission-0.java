class Solution {
    public boolean hasDuplicate(int[] nums) {
         if(nums==null){
            return false;
         }

         HashSet<Integer> array = new HashSet<>();

         for(int i =0; i<nums.length; i++){
            array.add(nums[i]);
         } 
         if(array.size()==nums.length){
            return false;
         }

         return true;
    }
}