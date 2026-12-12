package Pertemuan15JobLatihan;

import java.util.Scanner;

public class NilaiMhs02 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int jumlahMahasiswa = 0;
        int jumlahLulus = 0;
        int jumlahTidakLulus = 0;
        String tambah;

        do {
            System.out.println("Mahasiswa ke-" + (jumlahMahasiswa + 1));
            System.out.print("Nama: ");
            String nama = sc.nextLine();

            double kuis = inputNilai(sc, "Nilai Kuis: ");
            double uts = inputNilai(sc, "Nilai UTS: ");
            double uas = inputNilai(sc, "Nilai UAS: ");

            double[] tugas = new double[5];
            double totalTugas = 0;
            for (int i = 0; i < 5; i++) {
                tugas[i] = inputNilai(sc, "Nilai Tugas " + (i + 1) + ": ");
                totalTugas += tugas[i];
            }
            double rataTugas = totalTugas / 5;

            double na = hitungNilaiAkhir(kuis, uts, uas, rataTugas);
            String status = tentukanStatus(na);

            System.out.println("Nilai Akhir " + nama + ": " + na);
            System.out.println("Status: " + status);

            jumlahMahasiswa++;
            if (status.equals("LULUS")) {
                jumlahLulus++;
            } else {
                jumlahTidakLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t): ");
            tambah = sc.nextLine();
        } while (tambah.equalsIgnoreCase("y"));

        System.out.println("\n=== Rekap ===");
        System.out.println("Jumlah mahasiswa  : " + jumlahMahasiswa);
        System.out.println("Jumlah lulus      : " + jumlahLulus);
        System.out.println("Jumlah tidak lulus: " + jumlahTidakLulus);
    }

    public static double inputNilai(Scanner sc, String pesan) {
        System.out.print(pesan);
        double nilai = sc.nextDouble();

        while (nilai < 0 || nilai > 100) {
            System.out.println("Nilai tidak valid, ulangi!");
            System.out.print(pesan);
            nilai = sc.nextDouble();
        }
        sc.nextLine(); 
        return nilai;
    }

    public static double hitungNilaiAkhir(double kuis, double uts, double uas, double rataTugas) {
        return 0.35 * kuis + 0.15 * uts + 0.30 * uas + 0.20 * rataTugas;
    }

    public static String tentukanStatus(double na) {
        if (na > 50) {
            return "LULUS";
        }
        return "TIDAK LULUS";
    }
}
