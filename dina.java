
import java.util.Scanner;

public class dina {
    public static void main(String[] args) {
        Scanner hugg = new Scanner(System.in);

        System.out.println("warna favorit : ");
        String hatta = hugg.nextLine();

        System.out.println("umur : ");
        int umur = hugg.nextInt(); 

        System.out.println("anak ke : ");
        int anak = hugg.nextInt();

        System.out.println("favorit sport : ");
        String fav = hugg.next();

        System.out.println("warna favorit  : " + hatta );
        System.out.println("umur : " + umur );
        System.out.println("anak ke :" + anak);
        System.out.println(" favorit sport :" + fav );
        
    }
}
