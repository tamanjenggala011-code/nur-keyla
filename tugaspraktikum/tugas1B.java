import java.util.Scanner;

public class tugas1B {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input dari user
        System.out.print("Masukkan batas bawah: ");
        int batasBawah = scanner.nextInt();

        System.out.print("Masukkan batas atas: ");
        int batasAtas = scanner.nextInt();

        // Inisialisasi nilai awal Fibonacci
        int a = 0;
        int b = 1;

        System.out.println("Deret Fibonacci dari " + batasBawah + " sampai " + batasAtas + ":");

        // Proses dan cetak deret Fibonacci
        while (b <= batasAtas) {
            if (b >= batasBawah) {
                System.out.print(b + " ");
            }
            int temp = a + b;
            a = b;
            b = temp;
        }

        scanner.close();
    }
}


       
