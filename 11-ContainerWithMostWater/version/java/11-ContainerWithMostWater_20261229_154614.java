// Last updated: 29/12/2026, 15:46:14
1class Solution {
2    public int maxArea(int[] height) {
3        int left =0;
4        int right = height.length -1;
5        int max =0;
6        while(left < right){
7            int h = Math.min(height[left], height[right]);
8            int w = right - left;
9            int area = h*w;
10            max = Math.max(max,area);
11            if(height[left]< height[right]){
12                left++;
13            }else{
14                right--;
15            }
16        }
17        return max;
18        
19    }
20}