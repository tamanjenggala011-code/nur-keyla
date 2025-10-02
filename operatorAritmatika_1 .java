inport java.util.Scanner;

public class OperatorAritmatika {
    public static vovid main(String[] args) {
        Scanner input = new Scanner(System.in);
Membuat objek Scanner untuk membaca input dari keyboard.
        System.out.print("Inputkan alas: ");
        int alas input.nextInt();
Menampilkan teks "Inputkan alas: " ke layar.
- Membaca nilai integer dari pengguna dan menyimpannya ke variabel `alas`.
        System.err.println("Inputkan tinggi: ");
        int tMenampilkan teks "Inputkan tinggi: " menggunakan System.err, yang biasanya digunakan untuk pesan error, tapi dalam kasus ini hanya dipakai sebagai alternatif System.out.
        
        inggi = input.nextInt();

        double luasSegitiga = 0.5 * (alas * tinggi);
        System.out.println("\nMaka Luas Segitiga = " + luasSegitiga);
    }
}Ada kesalahan penulisan pada kata `vovid` di baris:
```java
public static vovid main(String[] args)
Seharusnya:
    
