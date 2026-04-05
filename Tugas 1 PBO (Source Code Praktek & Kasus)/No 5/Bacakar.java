import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Bacakar {

    public static void main(String[] args) throws IOException {
        /* Kamus */
        char cc; 
        int bil;

        // Membuat objek BufferedReader untuk membaca input
        InputStreamReader isr = new InputStreamReader(System.in);
        BufferedReader dataIn = new BufferedReader(isr);

        /* Algoritma */
        System.out.print("hello\n");
        System.out.print("baca 1 karakter : ");
        
        // Membaca karakter (mengambil karakter pertama dari baris yang diketik)
        cc = dataIn.readLine().charAt(0);
        
        System.out.print("baca 1 bilangan : ");
        
        // Membaca string lalu diubah (parsing) menjadi integer
        bil = Integer.parseInt(dataIn.readLine());

        /* Output Hasil */
        System.out.print(cc + "\n" + bil + "\n");
        System.out.print("bye \n");
    }
}