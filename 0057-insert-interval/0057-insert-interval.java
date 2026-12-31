class Solution {

  public static int[][] insert(int[][] intervals, int[] newInterval) {
    int n = intervals.length;
    int start = newInterval[0];
    int end = newInterval[1];

    int first = 0;
    while (first < n && intervals[first][1] < start) {
      first++;
    }

    int afterLast = n;
    while (afterLast > first && intervals[afterLast - 1][0] > end) {
      afterLast--;
    }

    if (first < afterLast) {
      start = Math.min(start, intervals[first][0]);
      end = Math.max(end, intervals[afterLast - 1][1]);
    }

    int[][] result = new int[n - (afterLast - first) + 1][];
    System.arraycopy(intervals, 0, result, 0, first);
    result[first] = new int[] {start, end};
    System.arraycopy(intervals, afterLast, result, first + 1, n - afterLast);
    return result;
  }
}