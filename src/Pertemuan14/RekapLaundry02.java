package Pertemuan14;

import java.util.Scanner;

public class RekapLaundry02 {

    static void inputData(int[][] data, String[] layanan, int[] harga, String[] hari, Scanner sc) {
        for (int i = 0; i < layanan.length; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            layanan[i] = sc.nextLine();
            System.out.print("Harga/kg: ");
            harga[i] = sc.nextInt();
            for (int j = 0; j < hari.length; j++) {
                System.out.print("  Berat " + hari[j] + ": ");
                data[i][j] = sc.nextInt();
            }
            sc.nextLine();
        }
    }

    static void tampilData(int[][] data, String[] layanan, int[] harga, String[] hari) {
        System.out.print("\nLayanan\t\tHarga\t");
        for (String h : hari) {
            System.out.print(h + "\t");
        }
        System.out.println();

        for (int i = 0; i < layanan.length; i++) {
            System.out.print(layanan[i] + "\t" + harga[i] + "\t");
            for (int j = 0; j < hari.length; j++) {
                System.out.print(data[i][j] + "\t");
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void layananTertinggi(int[][] data, String[] layanan) {
        int idxMax = 0;
        int max = totalPerLayanan(data, 0);
        for (int i = 1; i < layanan.length; i++) {
            int tot = totalPerLayanan(data, i);
            if (tot > max) {
                max = tot;
                idxMax = i;
            }
        }
        System.out.println("\nLayanan terberat: " + layanan[idxMax] + " (" + max + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxMax = 0;
        int max = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (j == 0 || totalHari > max) {
                max = totalHari;
                idxMax = j;
            }
        }
        return idxMax;
    }

    static void hitungPendapatan(int[][] data, String[] layanan, int[] harga) {
        int totalSemua = 0;
        System.out.println("\nPendapatan per layanan:");
        for (int i = 0; i < layanan.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            totalSemua += pendapatan;
            System.out.println(layanan[i] + ": Rp" + pendapatan);
        }
        System.out.println("Total pendapatan: Rp" + totalSemua);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah layanan: ");
        int jmlLayanan = sc.nextInt();
        System.out.print("Jumlah hari: ");
        int jmlHari = sc.nextInt();
        sc.nextLine();

        String[] layanan = new String[jmlLayanan];
        int[] harga = new int[jmlLayanan];
        String[] hari = new String[jmlHari];
        int[][] data = new int[jmlLayanan][jmlHari];

        for (int j = 0; j < jmlHari; j++) {
            hari[j] = "Hari ke-" + (j + 1);
        }

        inputData(data, layanan, harga, hari, sc);
        tampilData(data, layanan, harga, hari);

        System.out.println("\nTotal berat per layanan:");
        for (int i = 0; i < layanan.length; i++) {
            System.out.println(layanan[i] + ": " + totalPerLayanan(data, i) + " kg");
        }

        layananTertinggi(data, layanan);

        int idxSibuk = hariTersibuk(data);
        System.out.println("Hari tersibuk: " + hari[idxSibuk] + " (indeks " + idxSibuk + ")");

        hitungPendapatan(data, layanan, harga);
    }
}