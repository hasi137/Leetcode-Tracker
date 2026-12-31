# Last updated: 31/12/2026, 08:58:10
1class Solution:
2    def countSubstrings(self, s: str) -> int:
3        count = 0
4        n = len(s)
5
6        for i in range(n):
7            l = i
8            r = i
9
10            while l >= 0 and r < n and s[l] == s[r]:
11                count += 1
12                l -= 1
13                r += 1
14
15            l = i
16            r = i + 1
17
18            while l >= 0 and r < n and s[l] == s[r]:
19                count += 1
20                l -= 1
21                r += 1
22
23        return count