package operator_pemograman;

public class OperatorArimtmatika {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        System.out.print("Inputkan alas: ");
        int alas = input.nextInt();

        System.out.print("Inputkan tinggi: ");
        int tinggi = input.nextInt();

        double luasSegitiga = 0.5 * (alas * tinggi);
        System.out.println("\nMaka Luas Segitiga = " + luasSegitiga);
    }
}

