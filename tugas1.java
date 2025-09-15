
import java.util.Scanner;

public class tugas1 {
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);

        System.out.print("Masukan Total Belanja Anda : ");
        int Total = input.nextInt();

        if(Total>=50000) {
            System.out.println("Selamat Anda Mendapatkan Diskon 10%");
        }else 
        if(Total>=20000) {
            System.out.println("Selamat Anda Mendapatkan Diskon 5%");
        }else {
            System.out.println("Terimakasih Telah Belanja");
        }

        input.close();
    }
}
