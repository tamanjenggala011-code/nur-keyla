public class OperatorAritmatika {
    public static void main(String[] args) {
        int angka1 = 10;
        int angka2 = 5;
        int hasil;

        // Penjumlahan 
        hasil = angka1 + angka2;
        System.out.println("Hasil penjumlahan = " + hasil);
Menjumlahkan angka1 dan angka2 → 10 + 5 = 15

Output: Hasil penjumlahan = 15

        // Pengurangan
        hasil = angka1 - angka2;
        SysMengurangi angka1 dan angka2 → 10 - 5 = 5
        
        Output: Hasil pengurangan = 5tem.out.println("Hasil pengurangan = " + hasil);

        // Perkalian
        hasil = angka1 * angka2;
        SystMengalikan angka1 dan angka2 → 10 * 5 = 50
        
        Output: Hasil perkalian = 50em.out.println("Hasil perkalian = " + hasil);

        // Pembagian
        hasil = angka1 / angka2;
        System.out.println("Hasil pembagian = " + hasil);
Membagi angka1 dengan angka2 → 10 / 5 = 2

Karena keduanya bertipe int, hasil juga akan int (jika pembagian tidak habis, desimal akan dibuang).


        // Modulus
        hasil = angka1 % angka2;
        System.out.println("Hasil modulus = " + hasil);
    }Mengambil sisa hasil pembagian → 10 % 5 = 0
    
    Output: Hasil modulus = 0
}