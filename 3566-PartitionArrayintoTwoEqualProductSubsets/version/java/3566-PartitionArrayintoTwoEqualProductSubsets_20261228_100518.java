// Last updated: 28/12/2026, 10:05:18
1class Solution {
2    public boolean checkEqualPartitions(int[] nums, long target) {
3        long product =1;
4        for(int i =0;i<nums.length;i++){
5            product = product*nums[i];
6
7        }
8        if(product!= target * target){
9            return false;
10        }
11        return check(nums,target,0,1); 
12        
13    }
14    public boolean check(int[] nums,long target, int i,long value){
15        if(value == target){
16            return true;
17        }
18        if(i == nums.length || value > target){
19            return false;
20        }
21        return check(nums,target,i+1,value*nums[i])||check(nums,target,i+1,value);
22    }
23}