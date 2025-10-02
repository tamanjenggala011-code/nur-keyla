
import java.util.Scanner;

public class PenentuanLolosKerja {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input nama pelamar
        System.out.print("Masukkan nama pelamar: ");
        String nama = input.nextLine();

        // Input nilai tes tulis
        System.out.print("Masukkan nilai tes tulis (0-100): ");
        int nilaiTulis = input.nextInt();

        // Input nilai wawancara
        System.out.print("Masukkan nilai wawancara (0-100): ");
        int nilaiWawancara = input.nextInt();

        // Tentukan apakah pelamar lolos atau tidak
        if (nilaiTulis >= 70 && nilaiWawancara >= 75) {
            System.out.println("Selamat, " + nama + " dinyatakan lolos kerja di PT Hummatech.")…