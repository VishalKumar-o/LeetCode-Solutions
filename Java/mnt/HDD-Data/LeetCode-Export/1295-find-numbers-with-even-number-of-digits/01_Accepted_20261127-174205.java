class Solution {
    public boolean numHasEvenDigits(int num){
        int digitcount=0;
        while(num!=0){
            num/=10;
            digitcount++;
        }
        return digitcount%2==0;

    }
    public int findNumbers(int[] nums) {
        int evenCount=0;
        for(int i=0;i<nums.length;i++){
            if(numHasEvenDigits(nums[i])){
                evenCount++;
            }
        }
        return evenCount;
    }
}