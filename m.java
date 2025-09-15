public class m {
    public static void main(String[] args) {
        
        boolean pernyataan1 = true;
        boolean pernyataan2 = false;
    
        // && akan menghasilkan true apabila kedua kondisinya true
        System.out.println(pernyataan1 && pernyataan2);

        // && akan menghasilkan true apabila salah satunya kondisinya true
        System.out.println(pernyataan1 || pernyataan2);

         // && akan menghasilkan kebalikannya misal true maka akan false
        System.out.println(!pernyataan1);
    }

}
