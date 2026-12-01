class Solution {
public:

    int solve( int n,  int a, int b, int c){
        
        long currval_a = 1, currval_b = 1, currval_c = 1;
        long ans = 0;
        while( n-->0){
            ans = min( currval_a*a,min( currval_b*b, currval_c*c ) );
            if( ans == currval_a*a ) currval_a ++;
            if( ans == currval_b*b ) currval_b ++;
            if( ans == currval_c*c ) currval_c ++;
        }

        return ans;
    }

    long long solvediff(  long long n,  long long a, long long b, long long c ){

        long long naUbUc ;
        long long na, nb, nc, naIb, naIc, nbIc, naIbIc ;

        na = n/a;  nb = n/b;  nc = n/c;
        naIb = n/lcm(a,b);  naIc = n/lcm(a,c); nbIc = n/lcm(b,c);
        naIbIc = n/lcm( a,lcm(b, c) );

        return (na + nb + nc - naIb - naIc - nbIc + naIbIc );

    }

    int nthUglyNumber(int n, int a, int b, int c) {
        // return solve(n, a, b, c);

        long long temp;
        long long l = min(a, min(b, c)) ;
        long long h = 2*1e9;
        long long mid;
        long long ans = 0 ;
        while( l<=h ){

            mid = l + (h-l)/2 ;
            temp = solvediff( mid , a, b, c ) ;

            // cout<<mid<<" "<<temp<<"\n";
            if (temp >= n) {
                ans = mid;
                h = mid - 1;  
            } 
            else {
                l = mid + 1;
            }
        }

        return ans ;

    }
};