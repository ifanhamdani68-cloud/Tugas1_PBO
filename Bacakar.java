// NIM           : 13020240042
// Nama          : Ifan Hamdani
// Hari / Tanggal: Selasa, 05 April 2026
// Waktu         : 10:30 
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;

public class Bacakar {
    public static void main(String[] args) throws IOException {
        /* Kamus */
        char cc; 
        int bil;
        
        // Membuat objek BufferedReader untuk membaca input
        BufferedReader dataIn = new BufferedReader(new InputStreamReader(System.in));

        /* Algoritma */
        System.out.print("hello\n");
        
        System.out.print("baca 1 karakter: ");
        // Membaca baris teks, lalu mengambil karakter pertama (index 0)
        cc = dataIn.readLine().charAt(0);
        
        System.out.print("baca 1 bilangan: ");
        // Membaca teks lalu mengubahnya (parsing) menjadi angka bulat
        bil = Integer.parseInt(dataIn.readLine());
        
        /* Menampilkan hasil */
        System.out.println("Karakter yang diketik: " + cc);
        System.out.println("Bilangan yang diketik: " + bil);
        System.out.print("bye \n");
    }
}