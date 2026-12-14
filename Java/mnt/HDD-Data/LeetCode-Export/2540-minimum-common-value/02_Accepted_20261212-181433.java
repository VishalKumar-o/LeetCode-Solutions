class Solution {
    public int getCommon(int[] nums1, int[] nums2) {
        Set<Integer> set=new HashSet<>();
        for(int num:nums1)
        set.add(num);
        int count=0;
        for(int i=0;i<nums2.length;i++){
            if(set.contains(nums2[i]))
            return nums2[i];
        }
        return -1;

    }
}