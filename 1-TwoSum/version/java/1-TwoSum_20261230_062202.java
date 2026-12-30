// Last updated: 30/12/2026, 06:22:02
1class Solution {
2    public int[] twoSum(int[] nums, int target) {
3        int[] ans = new int[2];
4        int n = nums.length;
5        for(int i = 0;i<n;i++){
6            for(int j =i+1;j<n;j++){
7                if(nums[i] + nums[j] == target){
8                    ans[0] = i;
9                    ans[1] = j;
10
11                }
12            }
13        }
14        return ans;
15        
16    }
17}
18 