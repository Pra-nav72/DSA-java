class Numbers{
    public boolean isPrime(int n){
        if (n < 2){
            return false;
        }
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n%i == 0) {
                return false;
            }
        }
        return true;
    }



    // "sieve of eratosthenes" algorithm

    // all the array values will be false at start
    // 18. iterates from 2 to sqrt of n, then make every multiple of the number true
    // HERE true == NOT PRIME, false == PRIME
    // That's how we do not need to iterate for each element to find if it is prime
    // because all the multiples of a number is already flagged as not prime.

public void seive(int n, boolean[] primes){

    // 2 to sqrt(n)
    for (int i = 2; i*i <= n; i++) {
        //initially all the elements are 'false'
        if (!primes[i]){
            // every multiple of the element i is now 'true' means NOT PRIME
            for (int j = i*2; j < n; j+=i) {
                primes[j] = true;
            }
        }
    }
    //print all the 'false' element which is Prime
    for (int i = 2; i < n; i++) {
        if (!primes[i]) {
            System.out.print(i + " ");
        }
    }
}
    
}
public class PrimeNo {
    public static void main(String[] args) {
        Numbers num = new Numbers();
        int n = 100;
        System.out.println("simple isPrime Method");
        for (int i = 1; i <=n; i++) {
            if (num.isPrime(i)) {
                System.out.print(i + " ");
            }
        }

        // n+1 --> array should include 'n' i.e. 40;
        boolean[] primes = new boolean[n+1];
        System.out.println("\nusing \'sieve of eratosthenes\' algorithm' ");
        num.seive(n, primes);
    }
}
