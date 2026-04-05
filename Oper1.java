// NIM           : 13020240042
// Nama          : Ifan Hamdani
// Hari / Tanggal: Selasa, 05 April 2026
// Waktu         : 10:30 
public class Oper1 {
    public static void main(String[] args) {
        /* Kamus */
        int n = 10; /* 1010 dalam biner */
        int x = 1;  /* 0001 dalam biner */
        int y = 2;  /* 0010 dalam biner */

        /* Algoritma */
        System.out.println("n = " + n);
        System.out.println("x = " + x);
        System.out.println("y = " + y);
        System.out.println("n & 8 = " + (n & 8));       /* AND: 1010 & 1000 = 1000 (8) */
        System.out.println("x & ~x = " + (x & ~x));     /* AND dengan NOT dirinya sendiri = 0 */
        System.out.println("y << 1 = " + (y << 1));     /* Shift Left: Geser biner ke kiri (kali 2) */
        System.out.println("y >> 1 = " + (y >> 1));     /* Shift Right: Geser biner ke kanan (bagi 2) */
    }
}