package LatihanKuis2;

import java.util.Scanner;

public class PenyewaanKendaraan02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Deklarasi tarif kendaraan
        int tarifMotor = 75000;
        int tarifMobil = 250000;
        int tarifListrik = 50000;

        // Variabel untuk menyimpan data keseluruhan
        int jumlahMotor = 0;
        int jumlahMobil = 0;
        int jumlahListrik = 0;
        int jumlahDiskon = 0;

        double totalPendapatan = 0;
        double totalPembayaran = 0;
        double rataRata;

        double pembayaranTertinggi = 0;
        int nomorPelangganTertinggi = 0;

        // Input jumlah pelanggan
        System.out.print("Masukkan jumlah pelanggan: ");
        int jumlahPelanggan = sc.nextInt();

        // Perulangan utama untuk setiap pelanggan
        for (int i = 1; i <= jumlahPelanggan; i++) {

            System.out.println("\n===== PELANGGAN KE-" + i + " =====");

            // Menampilkan pilihan kendaraan
            System.out.println("Pilihan Kendaraan:");
            System.out.println("1. Sepeda Motor - Rp75.000/hari");
            System.out.println("2. Mobil - Rp250.000/hari");
            System.out.println("3. Sepeda Listrik - Rp50.000/hari");

            // Input pilihan kendaraan
            int pilihan;
            
            System.out.print("Pilih jenis kendaraan (1-3): ");
            pilihan = sc.nextInt();

            // Validasi pilihan kendaraan menggunakan while
            while (pilihan < 1 || pilihan > 3) {
                System.out.println("Pilihan tidak valid!");
                System.out.print("Masukkan pilihan kembali (1-3): ");
                pilihan = sc.nextInt();
            }

            // Variabel kendaraan dan tarif
            String jenisKendaraan = "";
            int tarif = 0;

            // Menentukan kendaraan menggunakan if-else
            if (pilihan == 1) {
                jenisKendaraan = "Sepeda Motor";
                tarif = tarifMotor;
                jumlahMotor++;
            } else if (pilihan == 2) {
                jenisKendaraan = "Mobil";
                tarif = tarifMobil;
                jumlahMobil++;
            } else {
                jenisKendaraan = "Sepeda Listrik";
                tarif = tarifListrik;
                jumlahListrik++;
            }

            // Input lama penyewaan
            System.out.print("Masukkan lama penyewaan (1-14 hari): ");
            int jumlahHari = sc.nextInt();

            // Nested loop untuk validasi jumlah hari
            while (jumlahHari < 1 || jumlahHari > 14) {
                System.out.println("Jumlah hari harus antara 1 sampai 14!");

                do {
                    System.out.print("Masukkan ulang jumlah hari: ");
                    jumlahHari = sc.nextInt();
                } while (jumlahHari < 1 || jumlahHari > 14);
            }

            // Menghitung biaya sebelum diskon
            double biayaAwal = tarif * jumlahHari;

            // Menghitung diskon
            double diskon = 0;

            if (jumlahHari > 5) {
                diskon = biayaAwal * 0.15;
                jumlahDiskon++;
            }

            // Menghitung pembayaran akhir
            double pembayaran = biayaAwal - diskon;

            // Menampilkan transaksi pelanggan
            System.out.println("\n--- DETAIL TRANSAKSI ---");
            System.out.println("Nomor Pelanggan       : " + i);
            System.out.println("Jenis Kendaraan       : " + jenisKendaraan);
            System.out.println("Lama Penyewaan        : " + jumlahHari + " hari");
            System.out.println("Total Sebelum Diskon  : Rp" + biayaAwal);
            System.out.println("Besar Diskon          : Rp" + diskon);
            System.out.println("Total Pembayaran      : Rp" + pembayaran);

            // Menghitung total pendapatan
            totalPendapatan += pembayaran;

            // Menghitung total pembayaran untuk rata-rata
            totalPembayaran += pembayaran;

            // Mencari pembayaran tertinggi
            if (pembayaran > pembayaranTertinggi) {
                pembayaranTertinggi = pembayaran;
                nomorPelangganTertinggi = i;
            }
        }

        // Menghitung rata-rata pembayaran
        if (jumlahPelanggan > 0) {
            rataRata = totalPembayaran / jumlahPelanggan;
        } else {
            rataRata = 0;
        }

        // Menampilkan laporan akhir
        System.out.println("\n==================================");
        System.out.println("       LAPORAN PENYEWAAN");
        System.out.println("==================================");

        System.out.println("Jumlah Seluruh Pelanggan : " + jumlahPelanggan);
        System.out.println("Jumlah Sepeda Motor      : " + jumlahMotor);
        System.out.println("Jumlah Mobil             : " + jumlahMobil);
        System.out.println("Jumlah Sepeda Listrik    : " + jumlahListrik);

        System.out.println("----------------------------------");
        System.out.println("Total Pendapatan         : Rp" + totalPendapatan);
        System.out.println("Rata-rata Pembayaran     : Rp" + rataRata);
        System.out.println("Pelanggan Mendapat Diskon: " + jumlahDiskon);

        System.out.println("----------------------------------");
        System.out.println("TRANSAKSI TERTINGGI");
        System.out.println("Nomor Pelanggan          : "
                + nomorPelangganTertinggi);
        System.out.println("Pembayaran Tertinggi     : Rp"
                + pembayaranTertinggi);

        System.out.println("==================================");

        sc.close();
    }
}

