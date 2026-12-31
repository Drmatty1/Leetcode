class Solution {
    public int numRescueBoats(int[] people, int limit) {
        int ans = 0;
        Arrays.sort(people);
        int n = people.length;
        int i=0, j = n-1;

        while(i<=j){
            if(i==j) return ans+1;
            if(people[j]+people[i]>limit){
                ans++;
                j--;
            }
            else {
                ans++;
                j--;
                i++;
            }
        }
        return ans;
    }
}
// 1 6 9  9 , limit 15