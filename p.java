import java.util.Scanner;

public class p {
  public static void main(String[] args) {

    Scanner input = new Scanner(System.in);

    System.out.print("Nama : ");
    String nama = input.nextLine();

    System.out.print("Umur : ");
    int umur = input.nextInt();

    System.out.print("Tinggi : ");
    double tinggi = input.nextDouble();

    System.out.print("Kelas : ");
    String kelas = input.next();

    System.out.print("Alamat : ");
    String alamat = input.next();

    System.out.print("Berat  : ");
    double berat = input.nextDouble();

    System.out.print("Pacar : ");
    boolean pacar = input.nextBoolean();

    System.out.print("Hobi : ");
    String hobi = input.next();

    System.out.print("Cita-cita : ");
    String cita = input.next();

    System.out.println("========Output========");
    System.out.println("Nama : " + nama);
    System.out.println("Umur : " + umur + " Tahun");
    System.out.println("Tinggi : " + tinggi + " Cm");
    System.out.println("Kelas : " + kelas);
    System.out.println("ALamat : " + alamat);
    System.out.println("Berat : " + berat + "Kg");
    System.out.println("pacaran : " + pacar);
    System.out.println("Hobi : " + hobi);
    System.out.println("Cita-cita : " + cita);

    input.close();
  }
}