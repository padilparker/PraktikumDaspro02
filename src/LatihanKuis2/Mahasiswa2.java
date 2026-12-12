package LatihanKuis2;

import java.util.Scanner;

public class Mahasiswa2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Jumlah mahasiswa: ");
        int n = sc.nextInt();

        double totalNilai = 0;
        int nilaiTertinggi = -1;
        int nilaiTerendah = 101;
        int tuntas = 0;
        int remidi = 0;

        String namaTertinggi = "";
        String namaTerendah = "";

        for (int i = 1; i <= n; i++) {

            System.out.println("Mahasiswa ke-" + i);

            System.out.print("Masukkan nama mahasiswa: ");
            String nama = sc.next();

            int nilai;
            do {
                System.out.print("Masukkan nilai: ");
                nilai = sc.nextInt();

                if (nilai < 0 || nilai > 100) {
                    System.out.println(
                            "Nilai harus 0-100. Ulangi input!");
                }

            } while (nilai < 0 || nilai > 100);

            totalNilai += nilai;

            if (nilai > nilaiTertinggi) {
                nilaiTertinggi = nilai;
                namaTertinggi = nama;
            }

            if (nilai < nilaiTerendah) {
                nilaiTerendah = nilai;
                namaTerendah = nama;
            }

            if (nilai >= 70) {
                tuntas++;
            } else {
                remidi++;
            }

            System.out.println("Nama mahasiswa : " + nama);
            System.out.println("Nilai          : " + nilai);

            if (nilai >= 70) {
                System.out.println("Status         : Tuntas");
            } else {
                System.out.println("Status         : Remidi");
            }
        }

        double rataRata = 0;

        if (n > 0) {
            rataRata = totalNilai / n;
        }

        System.out.println("     HASIL REKAPITULASI NILAI");
        System.out.println("Jumlah mahasiswa : " + n);
        System.out.println("Rata-rata        : " + rataRata);
        System.out.println("Nilai tertinggi  : " + nilaiTertinggi);
        System.out.println("Nama             : " + namaTertinggi);
        System.out.println("Nilai terendah   : " + nilaiTerendah);
        System.out.println("Nama             : " + namaTerendah);
        System.out.println("Tuntas (>= 70)   : " + tuntas);
        System.out.println("Remidi           : " + remidi);
    }
}
