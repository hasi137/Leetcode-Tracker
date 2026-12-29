// Last updated: 29/12/2026, 16:06:56
1class Solution {
2    public int majorityElement(int[] nums) {
3        int count =0;
4        int res =0;
5        for(int i =0;i<nums.length;i++){
6            if(count ==0){
7                res = nums[i];
8            }
9            if(nums[i] == res){
10                count++;
11            }else{
12                count--;
13            }
14        }
15        return res;
16
17                
18    }
19    
20}