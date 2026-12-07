// Last updated: 07/12/2026, 06:39:19
1class Solution {
2    public int findLHS(int[] nums) {
3        HashMap<Integer,Integer> map = new HashMap<>();
4        for(int i=0;i<nums.length;i++){
5            map.put(nums[i],map.getOrDefault(nums[i],0)+1);
6        }
7        int max =0;
8        for(int i=0;i<nums.length;i++){
9            if(map.containsKey(nums[i]+1)){
10                int count=map.get(nums[i])+map.get(nums[i]+1);
11                max = Math.max(max,count);
12
13
14            }
15        }
16        return max;
17        
18
19        
20    }
21}