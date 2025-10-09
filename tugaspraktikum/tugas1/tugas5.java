public class tugas5 {
    public static void main(String[] args) {
        String[] karyawan = {"Andi", "Budi", "Citra", "Dina", "Eka"};
        int hari = 1;

        System.out.println("Jadwal Shift Harian (Pasangan Unik):");

        for (int i = 0; i < karyawan.length - 1; i++) {
            for (int j = i + 1; j < karyawan.length; j++) {
                System.out.println("Hari " + hari + ": " + karyawan[i] + " & " + karyawan[j]);
                hari++;
            }
        }
    }
}

