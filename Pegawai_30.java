package jobsheet12;

import java.util.Scanner;

public class Pegawai_30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jmlPegawai;
        System.out.print("Masukkan jumlah pegawai : ");
        do {
            jmlPegawai = sc.nextInt();
            if (jmlPegawai < 0) {
                System.out.println("Jumlah pegawai tidak valid, ulangi!");
            }
        } while (jmlPegawai < 0);
        String[] listPegawai = new String[jmlPegawai];
        int[][] jamKerja = new int[jmlPegawai][5];

        for (int i = 0; i < listPegawai.length; i++) {
            System.out.print("Masukkan nama pegawai ke-" + (i + 1) + " : ");
            sc.nextLine();
            listPegawai[i] = sc.nextLine();
            for (int j = 0; j < jamKerja[i].length;) {
                System.out.print("Masukkan jam kerja hari ke-" + (j + 1) + " : ");
                jamKerja[i][j] = sc.nextInt();
                if (jamKerja[i][j] < 0 || jamKerja[i][j] > 12) {
                    System.out.println("Jam tidak valid, ulangi!");
                    continue;
                }
                j++;
            }
        }

    }

    static int cariJamTerbanyak(int[] jamKerja) {
        int terbanyak = -1;
        for (int jam : jamKerja) {
            if (terbanyak < jam) {
                terbanyak = jam;
            }
        }
        return terbanyak;
    }

    static String tentukanStatusLembur(int totalJam) {
        return totalJam > 40 ? "LEMBUR" : "TIDAK LEMBUR";
    }
}
