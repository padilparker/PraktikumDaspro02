package Pertemuan14;

import java.util.Scanner;

public class Kafe02 {
    static void Menu(String namaPelanggan, boolean isMember, int jamKunjung) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");
        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }
        if (jamKunjung >= 14 && jamKunjung <= 16) {
            System.out.println("Happy Hour! Diskon 20% untuk semua minuman");
        }
        System.out.println("MENU RESTO KAFE");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappucino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
    }

    static int hitungTotalHarga02(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};
        return hargaItems[pilihanMenu - 1] * banyakItem;
    }

    static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int diskon = 0;

        if (kodePromo.equals("DISKON50")) {
            diskon += (total * 50) / 100;
        } else if (kodePromo.equals("DISKON30")) {
            diskon += (total * 30) / 100;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            diskon += (total * 10) / 100;
        }

        return diskon;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("Apakah member? (y/n): ");
        boolean isMember = sc.nextLine().equalsIgnoreCase("y");
        System.out.print("Masukkan jam kunjung (0-24): ");
        int jamKunjung = sc.nextInt();

        Menu(nama, isMember, jamKunjung);

        int totalHarga = 0;
        String ulang = "y";

        while (ulang.equalsIgnoreCase("y")) {
            System.out.print("Pilih menu (1-6): ");
            int menu = sc.nextInt();

            if (menu < 1 || menu > 6) {
                System.out.println("Menu tidak tersedia");
            } else {
                System.out.print("Jumlah item: ");
                int jumlah = sc.nextInt();
                totalHarga += hitungTotalHarga02(menu, jumlah);
            }

            sc.nextLine();
            System.out.print("Pesan menu lain? (y/n): ");
            ulang = sc.nextLine();
        }

        System.out.print("Masukkan kode promo: ");
        String kodePromo = sc.nextLine();

        int diskon = hitungDiskon(totalHarga, kodePromo, isMember);
        int totalBayar = totalHarga - diskon;

        System.out.println("Total harga : Rp " + totalHarga);
        System.out.println("Diskon      : Rp " + diskon);
        System.out.println("Total bayar : Rp " + totalBayar);
    }
}