// Last updated: 28/12/2026, 07:12:55
1class Solution {
2    public int maxProduct(int[] nums) {
3        int first = 0;
4        int second = 0;
5        for(int i=0;i<nums.length;i++){
6            if(nums[i] > first){
7                second = first;
8                first = nums[i];   
9            }else if(nums[i] > second){
10                second = nums[i];
11            }
12        }
13        return((first -1) * (second-1));
14    }
15}