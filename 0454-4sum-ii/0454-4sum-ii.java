class Solution {
    public int fourSumCount(int[] nums1, int[] nums2, int[] nums3, int[] nums4) {
        int n1 = nums1.length, n2 = nums2.length, n3 = nums3.length, n4 = nums4.length;

        Arrays.sort(nums1);
        Arrays.sort(nums2);
        Arrays.sort(nums3);
        Arrays.sort(nums4);

        int ans = 0;
        for(int i=0; i<n1; i++){
            // if(i>0 && nums1[i] == nums1[i-1]) continue;

            for(int j=0; j<n2; j++){
                // if(j>0 && nums2[j] == nums2[j-1]) continue;
                
                int target = -nums1[i]-nums2[j];
                int p = 0, q = n4-1;

                while( p < n3 && q >= 0){
                    int sum = nums3[p]+nums4[q];

                    if(sum == target){
                    
                        int count3 = 1, count4 = 1;

                        p++;
                        while( p<n3 && nums3[p] == nums3[p-1]){ 
                            p++;
                            count3++;
                        }

                        q--;
                        while (q >= 0 && nums4[q] == nums4[q + 1]) {
                            count4++;
                            q--;
                        }

                        ans += count3*count4;
                        
                    }
                    else if(sum < target){
                        p++;
                    }
                    else q--;
                }

            }
        }

        return ans;
    }
}