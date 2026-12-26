
class Solution {

    List<Integer> findClosestElements_OP(int[] arr, int k, int x) {

        int low = 0;
        int high = arr.length - k;

        while (low < high) {

            int mid = low + (high - low) / 2;

            if (x - arr[mid] <= arr[mid + k] - x) {
                high = mid;
            } else {
                low = mid + 1;
            }
        }

        List<Integer> ans = new ArrayList<>();

        for (int i = low; i < low + k; i++) {
            ans.add(arr[i]);
        }

        return ans;
    }

    public List<Integer> findClosestElements(
            int[] arr, int k, int x) {

        int n = arr.length;

        // First index where arr[index] >= x
        int j = lowerBound(arr, x);

        // Element immediately smaller than x
        int i = j - 1;

        // Select k closest elements
        while (k-- > 0) {

            if (i < 0) {
                j++;
            }
            else if (j >= n) {
                i--;
            }
            else if (x - arr[i] <= arr[j] - x) {
                i--;
            }
            else {
                j++;
            }
        }

        // Selected elements occupy [i + 1, j - 1]
        List<Integer> ans = new ArrayList<>();

        for (int p = i + 1; p < j; p++) {
            ans.add(arr[p]);
        }

        return ans;
    }

    private int lowerBound(int[] arr, int x) {
        int low = 0;
        int high = arr.length;

        while (low < high) {
            int mid = low + (high - low) / 2;

            if (arr[mid] < x) {
                low = mid + 1;
            } else {
                high = mid;
            }
        }

        return low;
    }
}
