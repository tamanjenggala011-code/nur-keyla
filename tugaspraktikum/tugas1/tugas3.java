import java.util.LinkedList;
import java.util.Queue;
import java.util.Scanner;

public class tugas3 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        Queue<Integer> antrean = new LinkedList<>();
        final int kapasitas = 10;

        // Input jumlah pasien
        System.out.print("Masukkan jumlah pasien yang datang: ");
        int jumlahPasien = scanner.nextInt();

        // Proses penambahan pasien ke antrean
        for (int i = 1; i <= jumlahPasien; i++) {
            if (antrean.size() == kapasitas) {
                // Layani pasien pertama
                int dilayani = antrean.poll();
                System.out.println("Pasien nomor " + dilayani + " telah dilayani dan keluar dari antrean.");
            }

            // Tambahkan pasien baru
            antrean.add(i);
            System.out.println("Pasien nomor " + i + " masuk ke antrean.");
        }

        // Tampilkan antrean akhir
        System.out.println("\nPasien yang masih dalam antrean:");
        for (int nomor : antrean) {
            System.out.print(nomor + " ");
        }

        scanner.close();
    }
}
