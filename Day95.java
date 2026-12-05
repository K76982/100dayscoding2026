import java.util.Scanner;
public class Day95 {
    static int tambah(int a, int b) {
        return a + b;
    }
    static int kurang(int a, int b) {
        return a - b;
    }
    static int kali(int a, int b) {
        return a * b;
    }
    static double bagi(double a, double b) {
        return a / b;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan angka pertama: ");
        int a = sc.nextInt();
        System.out.print("Masukkan angka kedua: ");
        int b = sc.nextInt();

        System.out.println("Penjumlahan: " + tambah(a, b));
        System.out.println("Pengurangan: " + kurang(a, b));
        System.out.println("Perkalian: " + kali(a, b));

        if (b != 0) {
            System.out.println("Pembagian: " + bagi(a, b));
        } else {
            System.out.println("Pembagian tidak bisa dengan nol!");
        }

        sc.close();
    }
}
