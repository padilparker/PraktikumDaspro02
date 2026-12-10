package Pertemuan14;

public class PengunjungCafe02 {
    static void daftarPengunjung(int nomorMeja, String... namaPengunjung) {
        System.out.println("Nomor Meja: " + nomorMeja);
        System.out.println("Daftar Nama Pengunjung:");
        int no = 1;
        for (String nama : namaPengunjung) {
            System.out.println(no + ". " + nama);
            no++;
        }
    }

    static int hitungTotalBelanja(int... harga) {
        int total = 0;
        for (int h : harga) {
            total += h;
        }
        return total;
    }

    public static void main(String[] args) {
        daftarPengunjung(1, "Ali", "Budi", "Citra");
        System.out.println();

        String[] tamu = {"Andi"};
        daftarPengunjung(2, tamu);
        System.out.println();

        daftarPengunjung(3);
        System.out.println();

        // Uji hitungTotalBelanja dengan 1, 3, dan 5 argumen
        System.out.println("Total (1 argumen): Rp " + hitungTotalBelanja(15000));
        System.out.println("Total (3 argumen): Rp " + hitungTotalBelanja(15000, 20000, 12000));
        System.out.println("Total (5 argumen): Rp " + hitungTotalBelanja(15000, 20000, 22000, 10000, 18000));
    }
}