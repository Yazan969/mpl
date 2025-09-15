import java.util.Scanner;

public class t{
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        // Input angka pertama
        System.out.println("Masukan angka pertama");
        int angka1 = input.nextInt(40 );

        // Input angka kedua
        System.out.println(" Masukan angka kedua");
        int angka2 = input.nextInt(50 );

        // Hitung jumlah
        int hasil =angka1 + angka2;

        // Tampilankan hasil 
        System.out.println(" Masukan angka pertama" + angka1);
        System.out.println(" Masukan angka kedua " + angka2);
        System.out.println(" Hasil dari " + angka1 + " + " + angka2 + "adalah" + hasil);

        input.close();

}
}
