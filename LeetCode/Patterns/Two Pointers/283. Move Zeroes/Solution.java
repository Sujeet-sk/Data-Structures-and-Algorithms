class Solution {
    public void moveZeroes(int[] nums) {
        int i=0,j=i+1;
        while(j<nums.length){
            if(nums[i]!=nums[j]){
                int temp=nums[i];
                nums[i++]=nums[j];
                nums[j]=temp;
            }
            j++;
        }
    }
}