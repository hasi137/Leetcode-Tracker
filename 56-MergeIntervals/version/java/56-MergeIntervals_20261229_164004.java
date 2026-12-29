// Last updated: 29/12/2026, 16:40:04
1class Solution {
2    public int[][] merge(int[][] intervals) {
3
4        Arrays.sort(intervals, (a, b) -> a[0] - b[0]);
5
6        List<int[]> list = new ArrayList<>();
7
8        int start = intervals[0][0];
9        int end = intervals[0][1];
10
11        for (int i = 1; i < intervals.length; i++) {
12
13            if (intervals[i][0] <= end) {
14                end = Math.max(end, intervals[i][1]);
15            } else {
16                list.add(new int[]{start, end});
17                start = intervals[i][0];
18                end = intervals[i][1];
19            }
20        }
21
22        list.add(new int[]{start, end});
23
24        return list.toArray(new int[list.size()][]);
25    }
26}