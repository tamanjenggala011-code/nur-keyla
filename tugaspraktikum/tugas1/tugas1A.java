public class tugas1A {
    public static void main(String[] args) {
        int a = 0;
        int b = 1;

        System.out.print("Deret Fibonacci dari 0 sampai 100: ");
        System.out.print(a + " ");

        while (b <= 100) {
            System.out.print(b + " ");
            int temp = a + b;
            a = b;
            b = temp;
        }
    }
}

