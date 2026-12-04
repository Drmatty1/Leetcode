class Solution {
    int atMost(int[] nums, int k) {
        if (k < 0) return 0;
        int left = 0, oddCount = 0, total = 0;

        for (int right = 0; right < nums.length; right++) {
            oddCount += nums[right] & 1;
            while (oddCount > k) {
                oddCount -= nums[left] & 1;
                left++;
            }
            total += right - left + 1;
        }
        return total;
    }
    int sol_1(int[] nums, int k) {
        return atMost(nums, k) - atMost(nums, k - 1);
    }

    int sol_2(int[] nums, int k) {
        Map<Integer,Integer> map = new HashMap<>();
        int n = nums.length;
        map.put(0,1);
        int psum = 0;
        int ans= 0 ;
        for(int i=0; i<n; i++){
            psum += (nums[i]%2==1)?1:0;
            ans += map.getOrDefault(psum-k,0);
            map.put(psum, map.getOrDefault(psum,0)+1);
        }
        return ans;
    }

    int sol_OP(int[] A, int k) {
        int res = 0, i = 0, count = 0, n = A.length;
        for (int j = 0; j < n; j++) {
            if (A[j] % 2 == 1) {
                --k;
                count = 0;
            }
            while (k == 0) {
                k += A[i++] & 1;
                ++count;
            }
            res += count;
        }
        return res;
    }

    public int numberOfSubarrays(int[] nums, int k) {
        return sol_OP(nums,k);
    }
}