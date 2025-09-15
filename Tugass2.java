
import javax.swing.JOptionPane;

public class Tugass2 {

    public static void main(String[] args) {

        String belanjaa, uangg, hasill, hasil;

        belanjaa = JOptionPane.showInputDialog(null,
                "Masukan Total Belanja Anda: ",
                "Total Belanja",
                JOptionPane.QUESTION_MESSAGE);
        double belanja = Double.parseDouble(belanjaa);
        double diskon = 0;

        if (belanja >= 100000) {
            diskon = 0.20;
            JOptionPane.showMessageDialog(null, "Selamat Anda Mendapatkan Diskon Sebesar 20%");
        } else 
        if (belanja >= 50000) {
            diskon = 0.10;
            JOptionPane.showMessageDialog(null, "Selamat Anda Mendapatkan Diskon Sebesar 10%");
        } else 
        if (belanja >= 20000) {
            diskon = 0.05;
            JOptionPane.showMessageDialog(null, "Selamat Anda Mendapatkan Diskon Sebesar 5%");
        } else {
            JOptionPane.showMessageDialog(null, "Total Belanja Anda Belum Cukup Untuk Mendapatkan Diskon");
        }

        double totalDiskon = belanja * diskon;
        double totalBayar = belanja - totalDiskon;

        hasill = "Total Belanja\n"
                + "Belanja Anda   : Rp " + belanja + "\n"
                + "Diskon               : Rp " + totalDiskon + "\n"
                + "Total Bayar       : Rp " + totalBayar + "\n";

        JOptionPane.showMessageDialog(null,
                hasill,
                "Total Belanja",
                JOptionPane.INFORMATION_MESSAGE);

        uangg = JOptionPane.showInputDialog(null,
                "Masukan Uang Anda: ",
                "Pembayaran",
                JOptionPane.QUESTION_MESSAGE);
        double uang = Double.parseDouble(uangg);

        double Kembalian = uang - totalBayar;

        hasil = "Total Belanja\n\n"
                + "Belanja Anda   : Rp " + belanja + "\n"
                + "Diskon               : Rp " + totalDiskon + "\n"
                + "Total Bayar       : Rp " + totalBayar + "\n"
                + "Uang Anda        : Rp " + uang + "\n"
                + "Kembalian Anda   : Rp " + Kembalian + "\n\n"
                + "Terimakasih  Sudah Belanja Di Toko Kami!";

        JOptionPane.showMessageDialog(null,
                hasil,
                "Total Belanja",
                JOptionPane.INFORMATION_MESSAGE);

        if (uang == totalBayar) {
            JOptionPane.showMessageDialog(null, "Uang Anda Pas, Tidak Ada Kembalian");
        }
        if (uang <= totalBayar) {
            JOptionPane.showMessageDialog(null, "Uang Anda Kurang : " + Kembalian + " Rp");
        }
    }
}
