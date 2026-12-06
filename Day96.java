import java.util.Scanner;
public class Day96 {
    static int luasPersegi(int sisi) {
        return sisi * sisi;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Masukkan sisi persegi: ");
        int sisi = sc.nextInt();
        System.out.println("Luas persegi: " + luasPersegi(sisi));
        sc.close();
    }
}
