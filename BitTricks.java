public class BitTricks {

    static void swap(int a, int b) {
        a = a ^ b;
        b = a ^ b;
        a = a ^ b;

        System.out.println("a = " + a + " b = " + b);
    }

    static boolean isPowerOfTwo(int n) {
        return n > 0 && (n & (n - 1)) == 0;
    }

    static int countSetBits(int n) {
        int count = 0;

        while (n != 0) {
            n = n & (n - 1);
            count++;
        }

        return count;
    }

    static boolean isOdd(int n) {
        return (n & 1) != 0;
    }

    static int multiplyBy8(int n) {
        return n << 3;
    }

    static int divideBy4(int n) {
        return n >> 2;
    }

    public static void main(String[] args) {

        swap(10, 20);

        int[] arr = {0, 1, 2, 8, 15, 16, -5};

        for (int n : arr) {
            System.out.println("Number: " + n);
            System.out.println("Power of 2: " + isPowerOfTwo(n));
            System.out.println("Set bits: " + countSetBits(n));
            System.out.println("Odd: " + isOdd(n));
        }

        System.out.println("6 * 8 = " + multiplyBy8(6));
        System.out.println("20 / 4 = " + divideBy4(20));

        System.out.println(-8 >> 2);
        System.out.println(-8 >>> 2);
    }
}