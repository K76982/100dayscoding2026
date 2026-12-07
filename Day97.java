import java.util.Scanner;

public class Day97 {
static int nilai(int n) {
if (n <= 1) {
return n;
}
return nilai(n - 1) + nilai(n - 2);  
}  
public static void main(String[] args) {  
    Scanner sc = new Scanner(System.in);  
    System.out.print("Masukkan angka: ");  
    int n = sc.nextInt();  
    for (int i = 0; i < n; i++) {  
        System.out.print(nilai(i) + " ");  
    }  
    sc.close();  
}
}
