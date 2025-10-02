import java.util.Scanner;

public class perulangan12 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int menu = 0;
        do {
            System.out.println("-------------------------");
            System.out.println("Menu:\n1. penjumlahan\n2. pengurangan\n3. Keluar");
            System.out.print("Masukan menu pilihan Anda: ");
            menu = input.nextInt();
            switch (menu) {
                case 1:
                    System.out.println("Anda memilih menu PENJUMLAHAN");
                case 2:
                    System.out.println("Anda memilih menu PENGURANGAN");
                case 3:
                    System.out.println("Program berhenti!");
                    break;
            }
            System.out.println("\n");
        } while (menu != 3);
    }
}

    