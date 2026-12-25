class Solution {

    public int[][] kClosest(int[][] points, int k) {
        // Step 1: sort the points, closest first
        quickSort(points, 0, points.length - 1);

        // Step 2: return the first k points
        return Arrays.copyOfRange(points, 0, k);
    }

    void quickSort(int[][] points, int low, int high) {
        // 0 or 1 point left: nothing to sort
        if (low >= high) return;

        // put one point (the pivot) in its correct place
        int p = partition(points, low, high);

        quickSort(points, low, p - 1);    // sort the left part
        quickSort(points, p + 1, high);   // sort the right part
    }

    int partition(int[][] points, int low, int high) {
        // choose a random pivot and move it to the end
        int r = low + (int) (Math.random() * (high - low + 1));
        swap(points, r, high);

        int pivotDist = dist(points[high]);
        int i = low;                      // place for the next closer point

        for (int j = low; j < high; j++) {
            // is this point closer than the pivot?
            if (dist(points[j]) < pivotDist) {
                swap(points, i, j);       // move it to the left side
                i++;
            }
        }

        swap(points, i, high);            // put the pivot in its correct place
        return i;
    }

    // distance from (0, 0), without the square root
    int dist(int[] point) {
        int x = point[0];
        int y = point[1];
        return x * x + y * y;
    }

    // exchange two points
    void swap(int[][] points, int a, int b) {
        int[] temp = points[a];
        points[a] = points[b];
        points[b] = temp;
    }
}