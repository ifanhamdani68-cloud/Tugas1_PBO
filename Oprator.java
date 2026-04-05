// NIM           : 13020240042
// Nama          : Ifan Hamdani
// Hari / Tanggal: Selasa, 05 April 2026
// Waktu         : 10:30 
public class Oprator {
    public static void main(String[] args) {
        /* Kamus */
        boolean Bool1, Bool2, TF;
        int i, j, hsl;
        float x, y, res;

        /* Algoritma */
        System.out.println("Operasi Logika:");
        Bool1 = true; Bool2 = false;
        TF = Bool1 && Bool2; System.out.println("AND: " + TF);
        TF = Bool1 || Bool2; System.out.println("OR: " + TF);
        TF = !Bool1;         System.out.println("NOT: " + TF);
        TF = Bool1 ^ Bool2;  System.out.println("XOR: " + TF);

        System.out.println("\nOperasi Numerik:");
        i = 5; j = 2;
        hsl = i + j; System.out.println("Tambah: " + hsl);
        hsl = i - j; System.out.println("Kurang: " + hsl);
        hsl = i * j; System.out.println("Kali: " + hsl);
        res = (float)i / j; System.out.println("Bagi (float): " + res);

        System.out.println("\nOperasi Perbandingan:");
        TF = (i == j); System.out.println("Sama dengan: " + TF);
        TF = (i != j); System.out.println("Tidak sama: " + TF);
    }
}