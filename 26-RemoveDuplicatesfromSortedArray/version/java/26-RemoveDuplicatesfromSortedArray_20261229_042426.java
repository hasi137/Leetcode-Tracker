// Last updated: 29/12/2026, 04:24:26
1class Solution {
2    public int removeDuplicates(int[] nums) {
3        int res = 0;
4        for(int i =1;i<nums.length;i++){
5            if(nums[i]!= nums[res]){
6                res++;
7                nums[res] = nums[i];
8            }
9        }
10        return res +1;
11    }
12}