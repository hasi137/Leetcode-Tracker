// Last updated: 28/12/2026, 06:40:36
1class Solution {
2    public int arraySign(int[] nums) {
3        int count = 0;
4        for(int i:nums){
5            if(i==0){
6                return 0;
7            }else if(i<0){
8                count++;
9            }
10        }
11        if(count%2==0){
12            return 1;
13        }else{
14            return -1;
15        }
16    }
17}