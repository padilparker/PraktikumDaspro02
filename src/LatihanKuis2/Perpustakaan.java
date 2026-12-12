package LatihanKuis2;

import java.util.Scanner;

public class Perpustakaan {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int totalSeluruh = 0;
        int hariRamai = 0;
        int totalTertinggi = -1;
        int ruangRamai = 0;
        
        System.out.print("Jumlah ruang baca: ");
        int jumlahRuang = sc.nextInt();
        System.out.print("Jumlah hari: ");
        int jumlahHari = sc.nextInt();
        
        if (jumlahRuang <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah ruang dan hari harus lebih dari 0!");
        } else {
            for (int ruang = 1; ruang <= jumlahRuang; ruang++) {
                int totalRuang = 0;
                System.out.println("Ruang" + ruang);
                int hari = 1;

                while (hari <= jumlahHari) {
                    int pengunjung;

                    do {
                        System.out.print("Pengunjung hari ke-" + hari + ": ");
                        pengunjung = sc.nextInt();
                        if (pengunjung < 0) {
                            System.out.println("Tidak boleh negatif. Ulangi input!");
                        }
                    } while (pengunjung < 0);

                    totalRuang += pengunjung;

                    if (pengunjung > 50) {
                        hariRamai++;
                    }
                    hari++;
                }

                double rataRata = (double) totalRuang / jumlahHari;

                System.out.println("Ruang " + ruang + " - total: " + totalRuang + ", rata-rata per hari: " + rataRata);

                totalSeluruh += totalRuang;

                if (totalRuang > totalTertinggi) {
                    totalTertinggi = totalRuang;
                    ruangRamai = ruang;
                }
            }

            System.out.println("==============================");
            System.out.println("Total seluruh pengunjung : " + totalSeluruh);
            System.out.println("Ruang paling ramai       : " + ruangRamai);
            System.out.println("Hari ramai (>50)         : " + hariRamai);
        }
    }
}

