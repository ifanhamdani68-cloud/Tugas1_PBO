// NIM           : 13020240042
// Nama          : Ifan Hamdani
// Hari / Tanggal: Selasa, 05 April 2026
// Waktu         : 10:30 
public class Casting1 {
    public static void main(String[] args) {
        /* Kamus */
        int a = 5, b = 6;
        float d = 2.0f, e = 3.2f;
        char g = '5';
        double k = 3.14;

        /* Algoritma */
        System.out.println("a (int) ke float: " + (float)a);
        System.out.println("b (int) ke double: " + (double)b);
        System.out.println("d (float) ke int: " + (int)d);
        System.out.println(" (char) ke int: " + (int)g);   // Menghasilkan kode ASCII
        System.out.println("g (char) ke float: " + (float)g);
        System.out.println("k (double) ke int: " + (int)k); // Desimalnya akan hilang (pembulatan ke bawah)
        System.out.println(e);
    }
}