import java.util.Scanner;

public class Day91 {
    static int luas(int sisi) {
        return sisi * sisi;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan sisi: ");
        int sisi = sc.nextInt();

        System.out.println("Luas persegi: " + luas(sisi));

        sc.close();
    }
}
