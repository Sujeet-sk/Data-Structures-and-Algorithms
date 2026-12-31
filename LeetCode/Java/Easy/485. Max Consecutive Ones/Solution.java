class Solution {
    public int findMaxConsecutiveOnes(int[] nums) {
        int i=0,j=0;
        int max_count=0;
        int count=0;
        while(j<nums.length){
            if(nums[i]==1 && nums[j]==1) count++;
            else{
                max_count=Math.max(max_count,count);
                count=0;
                i=j+1;
            }
            j++;
        }
        max_count=Math.max(max_count,count);
        return max_count;
    }
}