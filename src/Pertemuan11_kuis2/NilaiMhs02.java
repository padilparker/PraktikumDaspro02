package Pertemuan11_kuis2;

import java.util.Scanner;

public class NilaiMhs02 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan Nama:");
        String Mahasiswa = sc.nextLine();
        sc.nextLine();
        System.out.print("Jumlah mahasiswa: ");
        int n = sc.nextInt();
        boolean TambahMHS = true;

        double totalNilai = 0;
        int tuntas = 0;

        for (int i = 1; i <= n; i++) {
            int nilai;

            do {
                System.out.print("Nilai UTS: ");
                nilai = sc.nextInt();

                if (nilai < 0 || nilai > 100) {
                    System.out.println("Nilai harus 0-100. Ulangi input!");
                }

            } while (nilai < 0 || nilai > 100);

            do {
                System.out.print("Nilai UAS: ");
                nilai = sc.nextInt();

                if (nilai < 0 || nilai > 100) {
                    System.out.println("Nilai harus 0-100. Ulangi input!");
                }

            } while (nilai < 0 || nilai > 100);

            do {
                System.out.print("Nilai tugas ke-" + i + ": ");
                nilai = sc.nextInt();

                if (nilai < 0 || nilai > 100) {
                    System.out.println("Nilai harus 0-100. Ulangi input!");
                }

            } while (nilai < 0 || nilai > 100);

            totalNilai += nilai;
            if (nilai >= 50) { 
                tuntas++;
            } else {

            }
        }

        double rataRata = totalNilai / 3;

        System.out.println("HASIL REKAPITULASI NILAI");
        System.out.println("Rata-rata       : " + rataRata);
        System.out.println("Status Tuntas  : " + tuntas);
        System.out.print("Apakah ingin menambahkan toko baru? (true/false): ");
        TambahMHS = sc.nextBoolean();
        sc.nextLine();
    }
}

