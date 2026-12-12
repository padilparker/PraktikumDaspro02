package Pertemuan15JobLatihan;

import java.util.Scanner;

public class Pegawai_02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah pegawai: ");
        int jumlahPegawai = sc.nextInt();
        sc.nextLine();

        String[] nama = new String[jumlahPegawai];
        int[][] jamKerja = new int[jumlahPegawai][5];

        for (int i = 0; i < jumlahPegawai; i++) {
            System.out.println("\nPegawai ke-" + (i + 1));
            System.out.print("Nama: ");
            nama[i] = sc.nextLine();

            for (int j = 0; j < 5; j++) {
                System.out.print("Jam kerja hari " + (j + 1) + ": ");
                jamKerja[i][j] = sc.nextInt();

                while (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    System.out.print("Jam kerja hari " + (j + 1) + ": ");
                    jamKerja[i][j] = sc.nextInt();
                }
            }
            sc.nextLine();
        }

        System.out.println("\n=== Rekap Pegawai ===");
        for (int i = 0; i < jumlahPegawai; i++) {
            int total = 0;
            for (int j = 0; j < 5; j++) {
                total += jamKerja[i][j];
            }

            int terbanyak = cariJamTerbanyak(jamKerja[i]);
            String status = tentukanStatusLembur(total);

            System.out.println(nama[i] + ": total " + total + ", terbanyak " + terbanyak + ", " + status);
        }

        System.out.println("=== Total Jam per Hari ===");
        int totalTertinggi = 0;
        int hariTertinggi = 1;

        for (int j = 0; j < 5; j++) {
            int totalHari = 0;
            for (int i = 0; i < jumlahPegawai; i++) {
                totalHari += jamKerja[i][j];
            }
            System.out.println("Hari " + (j + 1) + ": " + totalHari);

            if (totalHari > totalTertinggi) {
                totalTertinggi = totalHari;
                hariTertinggi = j + 1;
            }
        }

        System.out.println("Hari dengan total jam kerja tertinggi: hari " + hariTertinggi);
    }

    public static int cariJamTerbanyak(int[] jam) {
        int terbanyak = jam[0];
        for (int nilai : jam) {
            if (nilai > terbanyak) {
                terbanyak = nilai;
            }
        }
        return terbanyak;
    }

    public static String tentukanStatusLembur(int totalJam) {
        if (totalJam > 40) {
            return "LEMBUR";
        }
        return "TIDAK LEMBUR";
    }
}
