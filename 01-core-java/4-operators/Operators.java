public class Operators {

    static void arithmetic() {
        int a = 10, b = 3;
        System.out.println("=== 1. Arithmetic Operators ===");
        System.out.println("a + b = " + (a + b));
        System.out.println("a - b = " + (a - b));
        System.out.println("a * b = " + (a * b));
        System.out.println("a / b (int) = " + (a / b));
        System.out.println("10.0 / 3 (double) = " + (10.0 / 3));
        System.out.println("a % b = " + (a % b));
    }

    static void unary() {
        int a = 10;
        System.out.println("\n=== 2. Unary Operators ===");
        System.out.println("+a = " + (+a));
        System.out.println("-a = " + (-a));
        System.out.println("Post-increment a++ = " + (a++));
        System.out.println("Pre-increment ++a = " + (++a));
        System.out.println("Post-decrement a-- = " + (a--));
        System.out.println("Pre-decrement --a = " + (--a));
        System.out.println("!true = " + (!true));
        System.out.println("~5 = " + (~5));
        System.out.println("~(-2) = " + (~(-2)));
    }

    static void assignment() {
        int n = 10;
        System.out.println("\n=== 3. Assignment Operators ===");
        n += 5;
        System.out.println("n += 5 -> " + n);
        n -= 3;
        System.out.println("n -= 3 -> " + n);
        n *= 2;
        System.out.println("n *= 2 -> " + n);
        n /= 4;
        System.out.println("n /= 4 -> " + n);
        n %= 4;
        System.out.println("n %= 4 -> " + n);

        int m = 6;
        m &= 3;
        m |= 4;
        m ^= 3;
        m <<= 1;
        m >>= 1;
        m >>>= 1;
        System.out.println("After bitwise & shift assignments, m = " + m);

        int x = 5;
        x += 4.5;
        System.out.println("Implicit cast (x += 4.5) -> " + x);
    }

    static void relational() {
        int a = 10, b = 5;
        String s1 = new String("Java");
        String s2 = new String("Java");

        System.out.println("\n=== 4. Relational Operators ===");
        System.out.println("10 == 5 -> " + (a == b));
        System.out.println("10 != 5 -> " + (a != b));
        System.out.println("10 > 5  -> " + (a > b));
        System.out.println("10 < 5  -> " + (a < b));
        System.out.println("10 >= 10 -> " + (a >= 10));
        System.out.println("5 <= 10 -> " + (b <= a));
        System.out.println("String == -> " + (s1 == s2));
        System.out.println("String .equals() -> " + s1.equals(s2));
    }

    static void logical() {
        int a = 10, b = 20, c = 30;
        boolean shortCircuit = (a > b) && (10 / 0 == 0);

        System.out.println("\n=== 5. Logical Operators ===");
        System.out.println("a < b && b < c -> " + (a < b && b < c));
        System.out.println("a > b || b < c -> " + (a > b || b < c));
        System.out.println("!(a > b) -> " + (!(a > b)));
        System.out.println("Short-circuit safe result -> " + shortCircuit);
    }

    static void ternary() {
        int a = 10, b = 20;
        int max = (a > b) ? a : b;

        System.out.println("\n=== 6. Ternary Operator ===");
        System.out.println("Max of 10 and 20 -> " + max);
    }

    static void bitwise() {
        int a = 5, b = 3;
        System.out.println("\n=== 7. Bitwise Operators ===");
        System.out.println("5 & 3 = " + (a & b));
        System.out.println("5 | 3 = " + (a | b));
        System.out.println("5 ^ 3 = " + (a ^ b));
        System.out.println("~5 = " + (~a));

        int p = 5, q = 9;
        p = p ^ q;
        q = p ^ q;
        p = p ^ q;
        System.out.println("XOR Swap (5, 9) -> p = " + p + ", q = " + q);
    }

    static void shift() {
        byte a = 64;
        int shifted = a << 2;
        byte overflow = (byte) (a << 2);

        System.out.println("\n=== 8. Shift Operators ===");
        System.out.println("5 << 1 = " + (5 << 1));
        System.out.println("5 << 2 = " + (5 << 2));
        System.out.println("20 >> 2 = " + (20 >> 2));
        System.out.println("-8 >> 1 = " + (-8 >> 1));
        System.out.println("-8 >>> 2 = " + (-8 >>> 2));
        System.out.println("byte 64 << 2 as int = " + shifted);
        System.out.println("byte 64 << 2 as byte (overflow) = " + overflow);
    }

    static void precedence() {
        int r1 = 5 + 3 * 2;
        int r2 = (5 + 3) * 2;

        System.out.println("\n=== 9. Operator Precedence ===");
        System.out.println("5 + 3 * 2 = " + r1);
        System.out.println("(5 + 3) * 2 = " + r2);
    }

    public static void main(String[] args) {
        arithmetic();
        unary();
        assignment();
        relational();
        logical();
        ternary();
        bitwise();
        shift();
        precedence();
    }
}