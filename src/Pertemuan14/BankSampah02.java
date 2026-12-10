package Pertemuan14;

import java.util.Scanner;

public class BankSampah02 {

    static double[] inputSetoran(int n, Scanner sc) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Masukkan berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("DAFTAR BERAT SETORAN NASABAH");
        for (int i = 0; i < setoran.length; i++) {
            System.out.println("Nasabah ke-" + (i + 1) + ": " + setoran[i] + " kg");
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }


    static double hitungSaldo(double beratKg, double hargaPerKg) {
        return beratKg * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int idxTerbanyak = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[idxTerbanyak]) {
                idxTerbanyak = i;
            }
        }
        return idxTerbanyak;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        final double HARGA_PER_KG = 3000.0;

        System.out.print("Masukkan jumlah nasabah (N): ");
        int n = sc.nextInt();

        double[] dataSetoran = inputSetoran(n, sc);
        tampilSetoran(dataSetoran);

        double totalBerat = totalSetoran(dataSetoran);
        System.out.println("\nTotal berat setoran seluruh nasabah: " + totalBerat + " kg");

        System.out.println("SALDO SETIAP NASABAH (Rp3.000/kg)");
        for (int i = 0; i < dataSetoran.length; i++) {
            double saldo = hitungSaldo(dataSetoran[i], HARGA_PER_KG);
            System.out.println("Nasabah ke-" + (i + 1) + " (" + dataSetoran[i] + " kg): Rp " + saldo);
        }

        if (dataSetoran.length > 0) {
            int idxMax = nasabahTerbanyak(dataSetoran);
            System.out.println("Nasabah dengan setoran terbanyak adalah Nasabah ke-" + (idxMax + 1)
                    + " dengan berat " + dataSetoran[idxMax] + " kg");
        }
    }
}