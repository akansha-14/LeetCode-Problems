class Solution {
    public int removeDuplicates(int[] nums) {
      if(nums.length==0){
        return 0;
      }
      else{
        int a=0; // unique values in the arr
        for(int i=1;i<nums.length;i++){
            if(nums[a]!=nums[i]){
                a++;
                nums[a]=nums[i];
            }
            
        }
        return a+1;}}}
      