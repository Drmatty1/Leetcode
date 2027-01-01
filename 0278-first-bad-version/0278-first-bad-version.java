/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int i=1,j=n;
        int ps = -1;
        while(i<=j){
            int m = (j-i)/2+i;
            if(isBadVersion(m)){
                ps = m;
                j=m-1;
            }
            else i=m+1;
        }
        return ps;
    }
}