package jobsheet12;

import java.util.Scanner;

public class NilaiMhs30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String ulang = "";
        do {
            ulang = "";
            String nama;
            double[] nilaiTugas = new double[5];
            double nilaiKuis, UTS, UAS;
            
            for (int i = 0; i < nilaiTugas.length; i++) {
                nilaiTugas[i] = inputNilai("Tugas ke-" + i, sc);
            }
            nilaiKuis = inputNilai("Kuis", sc);
            UTS = inputNilai("UTS", sc);
            UAS = inputNilai("UAS", sc);

            System.out.println("Tambah mahasiswa? (y/t)");
            ulang = sc.nextLine();
        } while (ulang.equalsIgnoreCase("y"));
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
}
