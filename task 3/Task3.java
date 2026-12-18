import java.util.Scanner;

public class Task3 {
    static int slowCalls = 0;
    static int fastCalls = 0;

    static long slow(long a, long n, long m) {
        slowCalls++;
        if (n == 0) return 1 % m;
        return a * slow(a, n - 1, m) % m;
    }

    static long fast(long a, long n, long m) {
        fastCalls++;
        if (n == 0) return 1 % m;
        long half = fast(a, n / 2, m);
        long result = half * half % m;
        return n % 2 == 0 ? result : result * a % m;
    }

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long a = in.nextLong(), n = in.nextLong(), m = in.nextLong();
        System.out.println("fast: " + fast(a, n, m) + ", calls: " + fastCalls);
        try {
            System.out.println("slow: " + slow(a, n, m) + ", calls: " + slowCalls);
        } catch (StackOverflowError e) {
            System.out.println("slow: Error, calls: " + slowCalls);
        }
    }
}