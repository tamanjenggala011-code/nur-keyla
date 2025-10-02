import java.util.Scanner;
public class perulangan13 {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        int deret = 1;
        int deretsebelunya = 1;
        int penjumlah = 0;
        System.out.print("Jumlah deret: ");
        int jumlahdaret = input.nextInt();

        int i = 1;
        do {
            System.out.println(deret + " ");
            deret = deretsebelunya + penjumlah;
            penjumlah = deretsebelunya;
            deretsebelunya = deret;
            i++;
        } while (i <= jumlahdaret);
    }
}