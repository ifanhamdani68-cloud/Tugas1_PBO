// NIM           : 13020240042
// Nama          : Ifan Hamdani
// Hari / Tanggal: Selasa, 05 April 2026
// Waktu         : 10:30 
public class Ekspresi1 {
    public static void main(String[] args) {
        /* Kamus */
        int x = 1; int y = 2;
        float fx, fy;

        /* Algoritma */
        System.out.print("x / y (int) = " + (x / y) + "\n"); 
        System.out.print("x % y (rel) = " + (x % y) + "\n"); 

        /* Konversi ke float */
        fx = x;
        fy = y;
        System.out.print("x / y (float) = " + (fx / fy) + "\n");

        /* Casting */
        System.out.print("x / y (casting) = " + ((float)x / (float)y) + "\n");
    }
}