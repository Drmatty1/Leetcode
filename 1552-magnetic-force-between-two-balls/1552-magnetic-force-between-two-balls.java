class Solution {
    boolean check(int[] a, int mid, int balls) {
        
        int prev = a[0];
        balls--;

        for (int i=1; i<a.length; i++) {
            if (a[i]-prev >= mid ) {
                balls--;
                prev = a[i];
            }
        }

        return (balls<=0);
    }
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);
        int n = position.length;
        int l = 0, h = position[n-1];

        int ps = -1;
        while(l<h){
            int mid = (h-l)/2+l;
            if(check(position,mid,m)){
                ps = mid;
                l = mid+1;
            }
            else{
                h = mid;
            }
            
        }
        
        // System.out.println(check(position,1,m));
        // System.out.println(check(position,2,m));
        // System.out.println(check(position,3,m));
        // System.out.println(check(position,4,m));
        // System.out.println(check(position,5,m));
        // System.out.println(check(position,6,m));
        // System.out.println(check(position,7,m));
        // System.out.println(check(position,8,m));

        return ps;
    }
}