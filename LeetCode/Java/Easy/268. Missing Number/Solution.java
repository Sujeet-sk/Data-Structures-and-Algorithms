class Solution {
    public int missingNumber(int[] nums) {
        int n=nums.length;
        int sum=n*(n+1)/2;
        int arr_sum=0;
        for(int arr:nums){
            arr_sum+=arr;
        }
        int missing=sum-arr_sum;
        return missing;
    }
}