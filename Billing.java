public class Billing {

    static long toPaise(String rupees) {
        String[] p = rupees.split("\\.");

        long whole = Long.parseLong(p[0]);
        long decimal = 0;

        if (p.length > 1) {
            String d = p[1];

            if (d.length() > 2)
                throw new IllegalArgumentException("Maximum 2 decimals");

            if (d.length() == 1) d += "0";

            decimal = Long.parseLong(d);
        }

        return whole * 100 + decimal;
    }

    static long applyDiscount(long paise, int percent) {
        if (percent < 0 || percent > 100)
            throw new IllegalArgumentException("Invalid discount");

        return (paise * (100L - percent) + 50) / 100;
    }

    static long addGst(long paise, int rate) {
        return (paise * (100L + rate) + 50) / 100;
    }

    static String format(long paise) {
        return String.format("Rs. %d.%02d",
                paise / 100, Math.abs(paise % 100));
    }

    public static void main(String[] args) {

        long a = toPaise("0.10");
        long b = toPaise("0.20");

        System.out.println("0.1 + 0.2 = " + format(a + b));

        long item1 = toPaise("199.99");
        long item2 = toPaise("250.00");
        long item3 = toPaise("100.00");

        long total = item1 + item2 + item3;

        long discount = applyDiscount(total, 12);
        long finalBill = addGst(discount, 18);

        System.out.println("Original: " + format(total));
        System.out.println("Discount: " + format(discount));
        System.out.println("Final Bill: " + format(finalBill));
    }
}