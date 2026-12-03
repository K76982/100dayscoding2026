import java.util.Scanner;

public class Day93 {
    static void tampilkan(String nama, int umur) {
        System.out.println("\n=== DATA DIRI ===");
        System.out.println("Nama: " + nama);
        System.out.println("Umur: " + umur);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama: ");
        String nama = sc.nextLine();

        System.out.print("Masukkan umur: ");
        int umur = sc.nextInt();

        tampilkan(nama, umur);

        sc.close();
    }
}
