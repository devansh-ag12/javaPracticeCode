public class functions {
    public static void main(String[] args) {
        // System.out.println(factorial(16));
        // System.out.println(binomialCoefficient(10, 2));
        // System.out.println(checkPrime(100000000));
        // primesInRange(100);
        // System.out.println(binaryToDecimal(10001));
        System.out.println(decimalToBinary(89));
    }

    public static int product(int a, int b) {
        return a * b;
    }

    public static long factorial(int n) {
        long fact = 1;
        for (long i = n; i >= 1; i--) {
            fact *= i;
        }
        return fact;
    }

    public static long binomialCoefficient(int n, int r) {
        return factorial(n) / (factorial(r) * factorial(n - r));
    }

    public static boolean checkPrime(int n) {
        boolean isPrime = true;
        for (int i = 2; i <= Math.sqrt(n); i++) {
            if (n % i == 0) {
                isPrime = false;
                break;
            }
        }
        if (n <= 1) {
            System.out.println("Invalid input");
            return false;
        }
        return isPrime;
    }

    public static void primesInRange(int n) {
        for (int j = 2; j <= n; j++) {
            if (checkPrime(j)) {
                System.out.print(j + " ");
            }
        }
    }

    public static int binaryToDecimal(int n) {
        int pow = 0;
        int dec = 0;
        while (n > 0) {
            int lastDig = n % 10;
            dec += lastDig * Math.pow(2, pow);
            pow++;
            n /= 10;
        }
        return dec;
    }

    public static int decimalToBinary(int n){
        int pow = 0;
        int bin = 0;
        while(n>0){
            int rem = n%2;
            n/=2;
            bin+=rem*Math.pow(10, pow);
            pow++;
        }
        return bin;
    }
}
