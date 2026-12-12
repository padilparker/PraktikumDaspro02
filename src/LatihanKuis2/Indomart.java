package LatihanKuis2;

import java.util.Scanner;

public class Indomart {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        int jumlahPelanggan;
        int totalPendapatan = 0;
        int totalSemuaBarang = 0;
        
        System.out.println("Masukkan jumlah pelanggan: ");
        jumlahPelanggan = sc.nextInt();

        if (jumlahPelanggan <= 0) {
            System.out.println("Jumlah pelanggan harus lebih daripada 0");
        }

        for (int pelanggan = 1; pelanggan <= jumlahPelanggan; pelanggan++) {
            int barang;
            int hargaSatuan = 10000;
            double diskon = 0;

            do {
                System.out.println("Masukkan jumlah barang pelanggan " + pelanggan + ":");
                barang = sc.nextInt();

                if (barang <=0) {
                    System.out.println("Barang yang dimasukkan harus lebih dari 0");
                }
                
            } while (barang <=0);
            double totalAwal = barang * hargaSatuan;

            if (barang > 5) {
             diskon = 10;
            
            } else {
                
                System.out.println("Tidak dapat diskon karena kurang dari 5");
                
            }
            double potongan = totalAwal * diskon/100;
            double totalAkhir = totalAwal - potongan;
            totalSemuaBarang+=barang;
            totalPendapatan+=totalAkhir;
            System.out.println("Jumlah barang anda " + barang + ":");
            System.out.println("Total awal belanjaan anda adalah " + totalAwal + ":");
            System.out.println("Total harga sebelum diskon " + totalAwal + ":");
            System.out.println("total seluruh barang yang terjual " + totalSemuaBarang + ":");
            System.out.println("total pendapatan mini market " + totalPendapatan);
        }
    }
}