import java.util.Scanner;

public class tugas4 {
    public static void main(String[] args) {
        final String PIN_BENAR = "123456";
        int percobaan = 0;
        Scanner scanner = new Scanner(System.in);

        while (percobaan < 3) {
            System.out.print("Masukkan PIN Anda: ");
            String input = scanner.nextLine();

            // Validasi format: harus 6 digit angka
            if (!input.matches("\\d{6}")) {
                System.out.println("Format PIN tidak valid. Harus berupa 6 digit angka.");
                continue; // tidak dihitung sebagai percobaan
            }

            // Validasi PIN
            if (input.equals(PIN_BENAR)) {
                System.out.println("Selamat datang! Transaksi dapat dilanjutkan.");
                return; // keluar dari program
            } else {
                percobaan++;
                if (percobaan < 3) {
                    System.out.println("PIN salah. Sisa percobaan: " + (3 - percobaan));
                }
            }
        }
        // Jika gagal 3 kali
        System.out.println("Kartu diblokir. Silakan hubungi bank.");
        scanner.close();
    }
}

