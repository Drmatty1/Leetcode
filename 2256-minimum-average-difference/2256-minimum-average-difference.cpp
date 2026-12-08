class Solution {
public:
    int inf = (int)1e8;

    int minimumAverageDifference(vector<int>& nums) {
        int n = nums.size();
        long long total = 0;
        for(int e: nums) total += e;

        int res = -1;
        long diff = inf;
        long leftSum = 0;

        for(int i=0; i<n; i++){

            leftSum += nums[i];
            int l = i+1;
            long long rightSum = total-leftSum;
            int r = n-(i+1);

            long long x = leftSum / l;
            long long y = r>0 ? (rightSum/r) : 0 ;

            long newDiff = abs(x-y);

            if(newDiff < diff){
                diff = newDiff;
                res = i;
            }
        }
        return res;
    }
};