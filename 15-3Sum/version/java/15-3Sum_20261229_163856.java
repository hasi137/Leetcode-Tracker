// Last updated: 29/12/2026, 16:38:56
1class Solution {
2    public List<List<Integer>> threeSum(int[] nums) {
3        List<List<Integer>> ans= new ArrayList<>();
4        Arrays.sort(nums);
5        for(int i =0;i<nums.length - 2;i++){
6            if(i>0 && nums[i] == nums[i -1]){
7                continue;
8            }
9            int left = i+1;
10            int right = nums.length -1;
11            while(left < right){
12                int sum = nums[i] + nums[left]+nums[right];
13                if(sum ==0){
14                    ans.add(Arrays.asList(nums[i],nums[left],nums[right]));
15                    left++;
16                    right--;
17                    
18                    while(left < right && nums[left] ==nums[left -1]){
19                        left++;
20                    }
21                
22                    while(left < right && nums[right] == nums[right +1]){
23                    right--;
24                    }
25                }
26                else if(sum < 0){
27                    left++;
28                }else{
29                    right--;
30                }
31            }    
32
33        }
34        return ans;
35        
36    }
37}