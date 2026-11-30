class Solution {
    public int longestSubsequence(int[] arr, int difference) {
        Map<Integer, Integer> dp = new HashMap<>();
        int max = 1;

        for (int num : arr) {
            int prevLength = dp.getOrDefault(num - difference, 0);
            int currLength = prevLength + 1;
            
            dp.put(num, currLength);
            max = Math.max(max, currLength);
        }

        return max;
    }
}