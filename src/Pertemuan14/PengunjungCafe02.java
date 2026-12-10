package Pertemuan14;

public class PengunjungCafe02 {
    static void daftarPengunjung(String... namaPengunjung) {
        System.out.println("Daftar Nama Pengunjung:");
        int no = 1;
        for (String nama : namaPengunjung) {
            System.out.println(no + ". " + nama);
            no++;
        }
    }

    public static void main(String[] args) {
        daftarPengunjung("Ali", "Budi", "Citra");

        System.out.println();

        daftarPengunjung("Andi");

        System.out.println();

        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");

        System.out.println();

        String[] tamu = {"Ali", "Budi", "Citra"};
        daftarPengunjung(tamu);
    }
}