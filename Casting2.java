// NIM           : 13020240042
// Nama          : Ifan Hamdani
// Hari / Tanggal: Selasa, 05 April 2026
// Waktu         : 10:30 
public class Casting2 {
    public static void main(String[] args) {
        /* Kamus */
        int a;
        float d;
        double k;
        String n = "67", m = "45", l = "100.5";

        /* Algoritma */
        a = Integer.parseInt(n);    // Mengubah String ke Integer
        k = Double.parseDouble(m);  // Mengubah String ke Double
        d = Float.parseFloat(l);    // Mengubah String ke Float

        System.out.println("a: " + a);
        System.out.println("k: " + k);
        System.out.println("d: " + d);

        // Mengubah Angka kembali menjadi String
        String s = String.valueOf(a);
        System.out.println("s (String): " + s);
    }
}