class Solution {
    public int missingNumber(int[] nums) {
        //aproach 1
        // Arrays.sort(nums);
        // for(int i=0;i<nums.length;i++){
        //     if(nums[i]!=i)
        //     return i;
        // }
        // return nums.length;
        //aproach 2
        int n=nums.length;

        int sum=n*(n+1)/2;
        for(int i=0;i<n;i++){
            sum-=nums[i];
        }
        return sum;
    }
}