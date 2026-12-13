
class Solution {

    public int[][] kClosest(int[][] points, int k) {

        int left = 0;
        int right = points.length - 1;

        while (left <= right) {

            int pivotIndex = partition(points, left, right);

            if (pivotIndex == k - 1) {
                break;
            }
            else if (pivotIndex > k - 1) {
                right = pivotIndex - 1;
            }
            else {
                left = pivotIndex + 1;
            }
        }

        int[][] result = new int[k][2];

        for (int i = 0; i < k; i++) {
            result[i] = points[i];
        }

        return result;
    }

    private int partition(int[][] points, int left, int right) {

        int pivotIndex = left + (right - left) / 2;

        int[] temp = points[pivotIndex];
        points[pivotIndex] = points[right];
        points[right] = temp;

        int pivotDistance = distance(points[right]);

        int i = left;

        for (int j = left; j < right; j++) {

            if (distance(points[j]) < pivotDistance) {

                int[] swap = points[i];
                points[i] = points[j];
                points[j] = swap;

                i++;
            }
        }

        int[] swap = points[i];
        points[i] = points[right];
        points[right] = swap;

        return i;
    }

    private int distance(int[] point) {
        return point[0] * point[0] +
               point[1] * point[1];
    }
}
