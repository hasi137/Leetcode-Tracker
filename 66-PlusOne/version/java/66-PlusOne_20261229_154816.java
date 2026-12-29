// Last updated: 29/12/2026, 15:48:16
1class Solution {
2    public int[] plusOne(int[] digits) {
3        for (int i = digits.length - 1; i >= 0; i--) {
4            if (digits[i] < 9) {
5                digits[i]++;
6                return digits;
7            }
8            digits[i] = 0;
9        }
10        
11        int[] res = new int[digits.length + 1];
12        res[0] = 1;
13        return res;
14    }
15}