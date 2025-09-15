import java.io.Console;
public class ppp {
    public static void main(String[] args) {
        
        Console input = System.console();

        System.out.print("Nama : ");
        String nama = input.readLine();

        System.out.print("Umur : ");
        int umur = Integer.parseInt(input.readLine());

        System.out.print("Tinggi : ");
        double tinggi = Double.parseDouble(input.readLine());

        System.out.println("=========Output=========");
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur + " Tahun");
        System.out.println("Tinggi : " + tinggi + "Cm");
    }
    
}
