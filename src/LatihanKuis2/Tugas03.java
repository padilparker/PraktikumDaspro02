
package LatihanKuis2;

import java.util.Scanner;

public class Tugas03 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        boolean tambahToko = true;

        // Perulangan untuk menambahkan toko
        while (tambahToko) {

            // Input nama toko
            System.out.print("Masukkan nama toko: ");
            String namaToko = sc.nextLine();

            // Input jumlah hari
            int jumlahHari;

            do {
                System.out.print("Masukkan jumlah hari: ");
                jumlahHari = sc.nextInt();

                if (jumlahHari < 1) {
                    System.out.println("Jumlah hari minimal 1!");
                }
            } while (jumlahHari < 1);

            int pengunjungTerbanyak = -1;
            int hariTerbanyak = 0;

            // Perulangan hari
            int hari = 1;

            while (hari <= jumlahHari) {

                System.out.println("\n" + namaToko
                        + " - Hari ke-" + hari);

                // Input jumlah pengunjung
                int jumlahPengunjung;

                do {
                    System.out.print("Masukkan jumlah pengunjung: ");
                    jumlahPengunjung = sc.nextInt();

                    if (jumlahPengunjung < 1) {
                        System.out.println("Pengunjung minimal 1!");
                    }
                } while (jumlahPengunjung < 1);

                // Membandingkan jumlah pengunjung
                if (jumlahPengunjung > pengunjungTerbanyak) {
                    pengunjungTerbanyak = jumlahPengunjung;
                    hariTerbanyak = hari;
                }

                // Pindah ke hari berikutnya
                hari++;
            }

            // Output hari dengan pengunjung terbanyak
            System.out.println("\nToko: " + namaToko);
            System.out.println("Hari dengan pengunjung terbanyak: Hari ke-" + hariTerbanyak);

            // Membersihkan input Scanner
            sc.nextLine();

            // Menanyakan penambahan toko
            System.out.print("\nApakah ingin menambahkan toko baru? (true/false): ");
            tambahToko = sc.nextBoolean();

            sc.nextLine();
        }

        System.out.println("\nProgram selesai.");

        sc.close();
    }
}
