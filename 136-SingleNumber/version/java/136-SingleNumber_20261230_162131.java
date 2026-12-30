// Last updated: 30/12/2026, 16:21:31
1class Solution {
2    public int singleNumber(int[] nums) {
3        int result =0;
4        for(int num :nums){
5            result^=num;
6        }
7        return result; 
8            
9    }
10}