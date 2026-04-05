// NIM           : 13020240042
// Nama          : Ifan Hamdani
// Hari / Tanggal: Selasa, 05 April 2026
// Waktu         : 10:30 
public class Oper4 {
    public static void main(String[] args) {
        /* KAMUS */
        int i = 0, j = 0;
        char c = 8, d = 10;
        
        /* ALGORITMA */
        int e = (c > d) ? c : d; // Pilih yang lebih besar antara c dan d
        int k = (i > j) ? i : j;

        System.out.println("Nilai e = " + e);
        System.out.println("Nilai k = " + k);
        
        i = 2; j = 3;
        k = (i++ > j++) ? i : j; // i++ dan j++ akan bertambah setelah dibandingkan
        System.out.println("Nilai k setelah i=2, j=3 = " + k);
    }
}