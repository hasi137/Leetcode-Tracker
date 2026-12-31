# Last updated: 31/12/2026, 04:45:48
1class Solution:
2    def longestPalindrome(self, s: str) -> str:
3        start = 0
4        end = 0
5        for i in range(len(s)):
6            left =i
7            right =i
8            while(left >=0 and right < len(s) and s[left] == s[right]):
9                if right - left > end - start:
10                    start = left
11                    end = right
12                left-=1
13                right+=1 
14            left =i
15            right =i+1     
16            while(left >=0 and right < len(s) and s[left]== s[right]):
17                if right - left > end - start:
18                    start = left
19                    end = right
20                left-=1
21                right+=1          
22        return s[start:end+1]
23        