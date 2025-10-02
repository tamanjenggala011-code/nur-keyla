import javax.swing.JOptionPane;

public class percabanganif_6 {
    public static void main(String[] args) {
        String platnomor = JOptionPane.showInputDialog(message: "inputkan kode plat nomor kemdaraan");
        
        switch (platnomor) {
            case "P":
                System.out.println(x: "jember,banyuwangi,bondowoso,situbondo");
                break;

            case "N":
                System.out.println(x: "lumajang,probolinggo,pasuruan,malang");
                break;
                
            case "L":
                System.out.println(x: "surabaya");
                break;
            default:
                System.out.println(x: "yang anda inputkan tida tersedia pada data kami");
        }
    }
}

        

