class Solution {
    public int removeCoveredIntervals(int[][] intervals) {
        Arrays.sort(intervals, (a, b) -> a[0] != b[0] ? a[0] - b[0] : b[1] - a[1]);

        int count = 0;
        int maxEnd = 0;
        for (int[] in : intervals) {
            if (in[1] > maxEnd) {
                count++;
                maxEnd = in[1];
            }
        }
        return count;
    }
}