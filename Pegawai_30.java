package jobsheet12;

import java.util.Scanner;

public class Pegawai_30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int jmlPegawai;
        System.out.println("Masukkan jumlah pegawai : ");
        do {
            jmlPegawai = sc.nextInt();
            if (jmlPegawai < 0) {
                System.out.println("Jumlah pegawai tidak valid, ulangi!");
            }
        } while (jmlPegawai < 0);
        String[] listPegawai = new String[jmlPegawai];
        int[][] jamKerja = new int[jmlPegawai][5];
    }
}
