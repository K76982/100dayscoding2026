import java.util.Scanner;
public class Day92 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan angka: ");
        double angka = sc.nextDouble();
        String[] nama = {"Ceil", "Floor", "Round"};
        double[] hasil = {
            Math.ceil(angka),
            Math.floor(angka),
            Math.round(angka)
        };
        for (int i = 0; i < hasil.length; i++) {
            System.out.println(nama[i] + " : " + hasil[i]);
        }
        sc.close();
    }
}
