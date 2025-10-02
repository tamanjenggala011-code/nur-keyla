import java.util.Scanner;

public class tugas_3 {
    public static void main(String[] args) {
        Console input = System.console();

        System.out.println("Inputkan nama: ");
        String nama = input.readLine();

        System.out.println("Input angka: ");
        int angka = Integer.parseInt(input.readLine());

        System.out.println("Inputkan angka desimal: ");
        double desimal = Double.parseDouble(input.readLine());

        System.out.println("\n======= Output =======");
        System.out.println("Nama: " + nama);
        System.out.println("Angka: " + angka);
        System.out.println("Deseimal: " + desimal);
    }
}
