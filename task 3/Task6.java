import java.util.Scanner;
public class Task6 {
    static final int MAX_N = 20;
    static int calls = 0;
    static int moves = 0;
    static void hanoi(int n, char from, char to, char via) {
        calls++;
        if (n == 0) {
            return;
        }
        hanoi(n - 1, from, via, to);
        System.out.println("disk " + n + ": " + from + " -> " + to);
        moves++;
        hanoi(n - 1, via, to, from);
    }
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        if (!in.hasNextInt()) {
            System.out.println("Error: enter an integer n");
            return;
        }
        int n = in.nextInt();
        if (n < 0 || n > MAX_N) {
            System.out.println("Error: n must be from 0 to " + MAX_N);
            return;
        }
        hanoi(n,'A', 'C', 'B');
        System.out.println(moves);
        System.out.println("calls: " + calls);
    }
}