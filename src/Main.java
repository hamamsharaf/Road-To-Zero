import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int t = scanner.nextInt();
        for (int i = 0; i < t; i++) {
            long x = scanner.nextLong();
            long y = scanner.nextLong();
            long a = scanner.nextLong();
            long b = scanner.nextLong();
            if (x > y) {
                long temp = x;
                x = y;
                y = temp;
            }

            long cost;
            long cost1 = (x + y) * a;
            long cost2 = x * b + (y - x) * a;
            cost = Math.min(cost1, cost2);
            System.out.println(cost);
        }
    }
}