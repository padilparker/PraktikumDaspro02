package LatihanKuis2;

import java.util.Scanner;

public class RekapPenjualanAlatTulis {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        
        int buku, pulpen, pensil;
        int totalBuku = 0;
        int totalPulpen = 0;
        int totalPensil = 0;
        int totalSemua = 0;
        int totalHari;
        double rataBuku, rataPulpen, rataPensil;

        System.out.println("TOKO ALAT TULIS");

        for (int i = 1; i <= 5; i++) {
            System.out.println("Hari ke-" + i);
            totalHari = 0;
            for (int j = 1; j <= 4; j++) {
                if (j == 1) {
                    System.out.print("Jumlah Buku Tulis: ");
                    buku = sc.nextInt();
                    totalBuku += buku;
                    totalHari += buku;
                } else if (j == 2) {
                    System.out.print("Jumlah Pulpen: ");
                    pulpen = sc.nextInt();

                    totalPulpen += pulpen;
                    totalHari += pulpen;

                } else if (j == 3) {
                    System.out.print("Jumlah Pensil: ");
                    pensil = sc.nextInt();

                    totalPensil += pensil;
                    totalHari += pensil;
                }
            }

            System.out.println("Total penjualan hari ke-" + i + " = " + totalHari);
            totalSemua += totalHari;
        }

        System.out.println("TOTAL PENJUALAN PRODUK");
        System.out.println("Total Buku Tulis = " + totalBuku);
        System.out.println("Total Pulpen = " + totalPulpen);
        System.out.println("Total Pensil = " + totalPensil);

        System.out.println("TOTAL SELURUH PENJUALAN");
        System.out.println("Total seluruh penjualan = " + totalSemua);

        rataBuku = totalBuku / 5.0;
        rataPulpen = totalPulpen / 5.0;
        rataPensil = totalPensil / 5.0;

        System.out.println("RATA-RATA PENJUALAN");
        System.out.println("Rata-rata Buku Tulis = " + rataBuku);
        System.out.println("Rata-rata Pulpen = " + rataPulpen);
        System.out.println("Rata-rata Pensil = " + rataPensil);
    }
}
