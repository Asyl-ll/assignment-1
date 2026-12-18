import java.util.NoSuchElementException;
import java.util.Scanner;
public class Task7 {
    static int calls = 0;
    static int count = 0;
    static StringBuilder out = new StringBuilder();
    static void subsets(int i, int n, int left, String cur) {
        calls++;
        if (left == 0) {
            out.append(" {").append(cur).append("}");
            count++;
            return;
        }
        if (n - i + 1 < left) {
            return;
        }
        subsets(i + 1, n, left - 1, cur.isEmpty() ? "" + i : cur + "," + i);
        subsets(i + 1, n, left, cur);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        try {
            int n = in.nextInt(), k = in.nextInt();
            if (n < 0 || k < 0 || n > 20) {
                System.out.println("Error");
                return;
            }
            subsets(1, n, k, "");
            System.out.println(count + " subsets:" + out);
            System.out.println("calls: " + calls);
        } catch (NoSuchElementException e) {
            System.out.println("Error");
        }
    }
}