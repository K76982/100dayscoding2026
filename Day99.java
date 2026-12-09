import java.util.Scanner;

public class Day99 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan N: ");
        int n = sc.nextInt();

        for (int i = 2; i <= n; i++) {
            int jumlah = 0;

            for (int j = 1; j <= i; j++) {
                if (i % j == 0) {
                    jumlah++;
                }
            }

            if (jumlah == 2) {
                System.out.print(i + " ");
            }
        }

        sc.close();
    }
}
