// Last updated: 29/12/2026, 16:58:28
1class Solution {
2    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
3
4        if(nums1.length > nums2.length) {
5            return findMedianSortedArrays(nums2, nums1);
6        }
7
8        int n = nums1.length;
9        int m = nums2.length;
10
11        int left = 0;
12        int right = n;
13
14        while(left <= right) {
15
16            int i = (left + right) / 2;
17            int j = (n + m + 1) / 2 - i;
18
19            int a = (i == 0) ? Integer.MIN_VALUE : nums1[i-1];
20            int b = (i == n) ? Integer.MAX_VALUE : nums1[i];
21
22            int c = (j == 0) ? Integer.MIN_VALUE : nums2[j-1];
23            int d = (j == m) ? Integer.MAX_VALUE : nums2[j];
24
25            if(a <= d && c <= b) {
26
27                if((n + m) % 2 == 0) {
28                    return (Math.max(a,c) + (double)Math.min(b,d)) / 2;
29                }
30                else {
31                    return Math.max(a,c);
32                }
33            }
34            else if(a > d) {
35                right = i - 1;
36            }
37            else {
38                left = i + 1;
39            }
40        }
41
42        return 0;
43    }
44}