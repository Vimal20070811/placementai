public class SafeMath {

    static long add(int a, int b) {
        long result = (long) a + b;

        if (result > Integer.MAX_VALUE ||
            result < Integer.MIN_VALUE) {
            System.out.println("Addition Overflow");
        }

        return result;
    }

    static long multiply(int a, int b) {
        long result = (long) a * b;

        if (result > Integer.MAX_VALUE ||
            result < Integer.MIN_VALUE) {
            System.out.println("Multiplication Overflow");
        }

        return result;
    }

    static byte toByte(int value) {
        if (value < -128 || value > 127) {
            throw new ArithmeticException("Byte truncation detected");
        }

        return (byte) value;
    }

    public static void main(String[] args) {

        System.out.println(add(Integer.MAX_VALUE, 1));

        System.out.println(multiply(100000, 100000));

        try {
            System.out.println(toByte(200));
        } catch (ArithmeticException e) {
            System.out.println(e.getMessage());
        }
    }
}