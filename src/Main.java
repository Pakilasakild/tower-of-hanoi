import java.util.Scanner;

public class Main {
    static void hanoi(int n, char from, char to, char helper) {
        if (n == 0) {
            return;
        }
        hanoi(n - 1, from, helper, to);
        System.out.println("Disk: " + n + " moved " + from + " to " + to);
        hanoi(n - 1, helper, to, from);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        hanoi(n, 'A', 'C', 'B');
    }
}