import java.util.Scanner;
class OperatorBitwise {
    public static void main(String args[]){

        Scanner input = new Scanner(System.in);
        System.out.println("Masukan Nilai A");
        int a = input.nextInt();
        System.out.println("Masukan Nilai B");
        int b = input.nextInt();

        int hasil;

        hasil = a & b;
        System.out.println("Hasil dari a & b :")