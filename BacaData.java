// NIM           : 13020240042
// Nama          : Ifan Hamdani
// Hari / Tanggal: Selasa, 05 April 2026
// Waktu         : 10:30 
import java.util.Scanner; // 1. Memanggil "alat" untuk membaca input

public class BacaData {
    public static void main(String[] args) {
        /* Kamus */
        int a;
        Scanner masukan; // Menyiapkan variabel untuk alat Scanner

        /* Program */
        System.out.print("Contoh membaca dan menulis, ketik nilai integer: \n");
        
        masukan = new Scanner(System.in); // 2. Menghubungkan Scanner ke keyboard
        a = masukan.nextInt(); // 3. Program akan BERHENTI di sini sampai kamu ngetik angka dan tekan Enter
        
        System.out.println("Nilai yang dibaca : " + a);
        masukan.close();
    }
}