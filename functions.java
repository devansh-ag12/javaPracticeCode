public class functions {
    public static void main(String[] args) {
        // System.out.println(factorial(16));
        // System.out.println(binomialCoefficient(10, 2));
        // System.out.println(checkPrime(100000000));
        // primesInRange(100);
        // System.out.println(binaryToDecimal(10001));
        // System.out.println(decimalToBinary(89));
        // System.out.println(avgOf3Num(10.5, 12.5, 14.5));
        // System.out.println(checkPalindrome(1234321));
        System.out.println(sumOfDigits(12345678));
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

    public static int decimalToBinary(int n) {
        int pow = 0;
        int bin = 0;
        while (n > 0) {
            int rem = n % 2;
            n /= 2;
            bin += rem * Math.pow(10, pow);
            pow++;
        }
        return bin;
    }

    public static int avgOf3Num(int a, int b, int c) {
        return (a + b + c) / 3;
    }

    public static double avgOf3Num(double a, double b, double c) {
        return (a + b + c) / 3;
    }

    public static boolean checkPalindrome(int n) {
        int temp = n;
        int reverse = 0;
        while (temp > 0) {
            int ld = temp % 10;
            reverse = (reverse * 10) + ld;
            temp /= 10;
        }
        if (n == reverse) {
            return true;
        }
        return false;
    }

    public static int sumOfDigits(int n){
        int sum = 0;
        while(n>0){
            int ld = n%10;
            sum+=ld;
            n/=10;
        }
        return sum;
    }
}
