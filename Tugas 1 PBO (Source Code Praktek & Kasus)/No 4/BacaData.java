import java.util.Scanner;

/* contoh membaca integer menggunakan Class Scanner */
public class BacaData {

    public static void main(String[] args) {
        /* Kamus */
        int a;
        Scanner masukan;

        /* Program */
        System.out.print("Contoh membaca dan menulis, ketik nilai integer: \n");
        
        masukan = new Scanner(System.in);
        a = masukan.nextInt(); 
        
        /* Jika Anda menambah masukan.nextInt() lagi di sini tanpa menampungnya, 
           program akan meminta input kedua tapi tidak melakukan apa-apa dengan input itu.
        */

        System.out.println("Nilai yang dibaca: " + a);
        
        // Menutup scanner (good practice)
        masukan.close();
    }
}