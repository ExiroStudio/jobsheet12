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
        int[] totalJamPegawai = new int[jmlPegawai];
        int[] totalPerKolom = new int[5];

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
                totalJamPegawai[i] += jamKerja[i][j];
                totalPerKolom[j] += jamKerja[i][j];
                j++;
            }
        }

        for (int i = 0; i < jamKerja.length; i++) {
            System.out.printf("%s : total %s, terbanyak %s, %s%n", listPegawai[i], totalJamPegawai[i],
                    cariJamTerbanyak(jamKerja[i]), tentukanStatusLembur(totalJamPegawai[i]));
        }
        System.out.printf("Total per kolom (hari 1-5): %s - hari tertinggi adalah hari %s%n",
                tampilkanKolom(totalPerKolom), cariHariTertinggi(totalPerKolom));
        sc.close();
    }

    static String tampilkanKolom(int[] kolom) {
        String tampilan = "";
        for (int k : kolom) {
            if (tampilan == "") {
                tampilan = "" + k;
            } else {
                tampilan = tampilan + ", " + k;
            }
        }
        return tampilan;
    }

    static int cariHariTertinggi(int[] hari) {
        int terbanyak = -1;
        int indexTertinggi = -1;
        for (int i = 0; i < hari.length; i++) {
            if (terbanyak < hari[i]) {
                terbanyak = hari[i];
                indexTertinggi = i;
            }
        }
        return indexTertinggi + 1;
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
