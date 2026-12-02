package Pertemuan13;

import java.util.Scanner;

public class TugasSurveiKepuasan {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        int[][] hasil = new int[10][6];

        System.out.println("SURVEI KEPUASAN PELANGGAN");

        for (int i = 0; i < 10; i++) {
            System.out.println("\nResponden ke-" + (i + 1));

            for (int j = 0; j < 6; j++) {
                System.out.print("Pertanyaan ke-" + (j + 1) + " (1-5): ");
                int nilai = sc.nextInt();

                while (nilai < 1 || nilai > 5) {
                    System.out.print("Masukkan nilai 1-5: ");
                    nilai = sc.nextInt();
                }

                hasil[i][j] = nilai;
            }
        }

        System.out.println("RATA-RATA SETIAP RESPONDEN");

        for (int i = 0; i < 10; i++) {
            int total = 0;

            for (int j = 0; j < 6; j++) {
                total += hasil[i][j];
            }

            double rataResponden = total / 6.0;

            System.out.printf("Responden ke-%d: %.2f%n", (i + 1), rataResponden);
        }

        System.out.println("RATA-RATA SETIAP PERTANYAAN");

        for (int j = 0; j < 6; j++) {
            int total = 0;

            for (int i = 0; i < 10; i++) {
                total += hasil[i][j];
            }

            double rataPertanyaan = total / 10.0;

            System.out.printf("Pertanyaan ke-%d: %.2f%n", (j + 1), rataPertanyaan);
        }

        System.out.println("RATA-RATA KESELURUHAN");

        int total = 0;

        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 6; j++) {
                total += hasil[i][j];
            }
        }

        double rataKeseluruhan = total / 60.0;

        System.out.printf("Rata-rata keseluruhan: %.2f%n", rataKeseluruhan);

    }
}

