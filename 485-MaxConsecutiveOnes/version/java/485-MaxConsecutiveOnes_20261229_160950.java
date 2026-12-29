// Last updated: 29/12/2026, 16:09:50
1class Solution {
2    public int findMaxConsecutiveOnes(int[] nums) {
3        int count =0;
4        int max=0;
5        for(int i =0;i<nums.length;i++){
6            if(nums[i] == 1){
7                count++;
8            }else{
9                count =0;
10            }
11            if(count > max){
12                max = count;
13            }
14        } 
15        return max;       
16    }
17}