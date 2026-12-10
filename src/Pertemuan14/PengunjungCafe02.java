package Pertemuan14;

public class PengunjungCafe02 {
    static void daftarPengunjung(String... namaPengunjung) {

        System.out.println("Daftar Nama Pengunjung:");

        for (int i = 0; i < namaPengunjung.length; i++) {
            System.out.println((i + 1) + ". " + namaPengunjung[i]);
        }

    }
    public static void main(String[] args) {

        daftarPengunjung("Ali", "Budi", "Citra");

        System.out.println();

        daftarPengunjung("Andi");

        System.out.println();

        daftarPengunjung("Doni", "Eti", "Fahmi", "Galih");

    }
}
