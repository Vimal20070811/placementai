public class TypePromotion {

    static void show(Object o) {
        System.out.println(o + " : " +
                o.getClass().getSimpleName());
    }

    public static void main(String[] args) {

        byte a = 10;
        byte b = 20;

        show(a + b);

        char ch = 'A';
        int n = 10;

        show(ch + n);

        int x = 3;
        x *= 2.5;

        System.out.println("Compound assignment: " + x);

        int p = 5;
        int q = 2;

        show(p / q);

        show((double) p / q);

        int big = 16777217;
        float f = big;

        System.out.println("Original int: " + big);
        System.out.println("Converted float: " + f);

        show(f);
    }
}