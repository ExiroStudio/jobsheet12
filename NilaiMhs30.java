package jobsheet12;

import java.util.Scanner;

public class NilaiMhs30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ulang = "";
        int jmlMhs = 0, jmlLulus = 0, jmlTdkLulus = 0;
        do {
            ulang = "";
            String nama, status;
            double[] nilaiTugas = new double[5];
            double nilaiKuis, UTS, UAS, NA, rata2Tugas, totalTugas = 0;

            System.out.print("Masukkan nama mahasiswa : ");
            nama = sc.nextLine();

            for (int i = 0; i < nilaiTugas.length; i++) {
                nilaiTugas[i] = inputNilai("Tugas ke-" + (i + 1), sc);
                totalTugas += nilaiTugas[i];
            }
            rata2Tugas = totalTugas / nilaiTugas.length;
            nilaiKuis = inputNilai("Kuis", sc);
            UTS = inputNilai("UTS", sc);
            UAS = inputNilai("UAS", sc);

            NA = hitungNilaiAkhir(nilaiKuis, UTS, UAS, rata2Tugas);
            status = tentukanStatus(NA);

            System.out.printf("%-11s : %s%n", "Nama", nama);
            System.out.printf("%-11s : %s%n", "Nilai Akhir", NA);
            System.out.printf("%-11s : %s%n", "Status", status);

            jmlMhs++;
            if (status.equalsIgnoreCase("lulus")) {
                jmlLulus++;
            } else {
                jmlTdkLulus++;
            }

            System.out.print("Tambah mahasiswa? (y/t)");
            sc.nextLine();
            ulang = sc.nextLine();
        } while (ulang.equalsIgnoreCase("y"));
        System.out.printf("%-18s : %s%n", "Jumlah Mahasiswa", jmlMhs);
        System.out.printf("%-18s : %s%n", "Jumlah Lulus", jmlLulus);
        System.out.printf("%-18s : %s%n", "Jumlah Tidak Lulus", jmlTdkLulus);
        sc.close();
    }

    static double inputNilai(String namaNilai, Scanner sc) {
        double nilai = 0;
        do {
            System.out.print("Masukkan nilai " + namaNilai + " : ");
            nilai = sc.nextDouble();
            if (nilai < 0 || nilai > 100) {
                System.out.println("Nilai " + namaNilai + " tidak valid. Ulangi!");
            }
        } while (nilai < 0 || nilai > 100);
        return nilai;
    }

    static double hitungNilaiAkhir(double nilaiKuis, double UTS, double UAS, double rata2Tugas) {
        return (nilaiKuis * 0.35) + (UTS * 0.15) + (UAS * 0.30) + (rata2Tugas * 0.20);
    }

    static String tentukanStatus(double NA) {
        return NA > 50 ? "LULUS" : "TIDAK LULUS";
    }
}
