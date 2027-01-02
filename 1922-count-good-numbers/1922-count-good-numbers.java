class Solution {
    long mod = 1000000007;
    public long solve(long x , long n)
    {
        if(n == 0 )
        {
            return 1;
        }

        if(n % 2 == 0)
        {
            return solve((x*x)% mod , n/2);
        }
        else
        {
            return (x * solve((x*x)% mod , n/2)) % mod;
        }
    }
    public int countGoodNumbers(long n) {

        long even = (n+1)/2;
        long odd = n / 2;

        long res = (solve(5,even)* solve(4,odd)) % mod;

        return (int) res ;


        
    }
}