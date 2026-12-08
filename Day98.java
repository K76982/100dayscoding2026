import java.util.Scanner;

public class Day98 {
    static int fibonacci(int n) {
        if (n < 2) return n;
        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan N: ");
        int n = sc.nextInt();
        int i = 0;

        while (i < n) {
            System.out.print(fibonacci(i) + " ");
            i++;
        }
      sc.close();
    }
}
