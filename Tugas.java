import java.util.Scanner;

public class Tugas {
    
    public static void main(String[] args) {
        
        Scanner input = new Scanner(System.in);
        
        System.out.print("Masukan Angka Pertama : ");
        int angka1 = input.nextInt();

        System.out.print("Masukan Angka Kedua : ");
        int angka2 = input.nextInt();

        int hasil = angka1 + angka2;

        System.out.println("Angka Pertama : " + angka1);
        System.out.println("Angka Kedua : " + angka2);
        System.out.println("Hasil Dari : " + angka1 + " + " + angka2 + " Adalah = " + hasil);

        input.close();
    }
}
