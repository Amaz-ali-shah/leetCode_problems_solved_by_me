class Solution {
    public int minMeetingRooms(int[][] intervals) {
        if (intervals == null || intervals.length == 0) return 0;

        // 1. Sort by start time
        Arrays.sort(intervals, (a, b) -> Integer.compare(a[0], b[0]));

        // 2. Min-heap to track end times of ongoing meetings
        PriorityQueue<Integer> pq = new PriorityQueue<>((a, b) -> a - b);
        pq.offer(intervals[0][1]);

        for (int i = 1; i < intervals.length; i++) {
            // If the earliest ending room is free, reuse it
            if (intervals[i][0] >= pq.peek()) {
                pq.poll();
            }
            // Add the current meeting's end time
            pq.offer(intervals[i][1]);
        }

        // The heap size is the number of rooms needed
        return pq.size();
    }
}
