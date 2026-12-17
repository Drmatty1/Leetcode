class Solution {
    public int reachNumber(int target) {
        target = Math.abs(target);

        long sum = 0;
        int n = 0;

        while (sum < target || (sum - target) % 2 != 0) {
            n++;
            sum += n;
        }

        return n;
    }
}