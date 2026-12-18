import java.util.Scanner;
public class task4 {
    static long calls = 0;

    static long g(int n, long p, long q) {
        calls++;
        if (n == 0) return p;
        if (n == 1) return q;
        return g(n - 1, p, q) + g(n - 2, p, q);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        long p = in.nextLong(), q = in.nextLong();
        int n = in.nextInt();
        if (n < 0 || n > 40) {
            System.out.println("Error: n must be from 0 to 40");
            return;
        }
        System.out.println(g(n, p, q) + " (calls: " + calls + ")");
    }
}