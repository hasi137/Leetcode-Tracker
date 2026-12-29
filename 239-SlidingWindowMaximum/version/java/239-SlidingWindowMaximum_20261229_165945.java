// Last updated: 29/12/2026, 16:59:45
1class Solution {
2    public int[] maxSlidingWindow(int[] nums, int k) {
3        int n = nums.length;
4        int[] result = new int[n - k + 1];
5
6        Deque<Integer> deque = new LinkedList<>();
7
8        for (int i = 0; i < n; i++) {
9            while (!deque.isEmpty() && deque.peekFirst() <= i - k) {
10                deque.pollFirst();
11            }
12            while (!deque.isEmpty() && nums[deque.peekLast()] < nums[i]) {
13                deque.pollLast();
14            }
15            deque.offerLast(i);
16            if (i >= k - 1) {
17                result[i - k + 1] = nums[deque.peekFirst()];
18            }
19        }
20
21        return result;
22    }
23}