import java.io.*;
public class pp {
    public static void main(String[] args)throws IOException {
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));

        System.out.print("Nama : ");
        String nama = input.readLine();

        System.out.print("Umur : ");
        int umur = Integer.parseInt(input.readLine());

        System.out.print("Tinggi : ");
        double tinggi = Double.parseDouble(input.readLine());

        System.out.println("=========Output========");
        System.out.println("Nama : " + nama);
        System.out.println("Umur : " + umur + " Tahun");
        System.out.println("Tinggi : " + tinggi + " Cm");


        
    }
}
