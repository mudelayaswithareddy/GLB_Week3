class CountGoodNumbers {
    public int countGoodNumbers(long n) {
        long mod = 1000000007;

        long even = (n + 1) / 2;
        long odd = n / 2;

        return (int)((pow(5, even, mod) * pow(4, odd, mod)) % mod);
    }

    public long pow(long base, long exp, long mod) {
        long result = 1;

        while (exp > 0) {
            if (exp % 2 == 1) {
                result = (result * base) % mod;
            }

            base = (base * base) % mod;
            exp = exp / 2;
        }

        return result;
    }
}