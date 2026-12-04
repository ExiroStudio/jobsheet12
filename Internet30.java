package jobsheet12;

import java.util.Scanner;

public class Internet30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] hasilUji = new double[5];
        int jumlahGagal = 0;
        double rata2;
        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
        rata2 = hitungRataRata(hasilUji, jumlahGagal);
        System.out.printf("Uji gagal = %s, rata-rata uji berhasil = %s, status = %s%n", jumlahGagal, rata2,
                tentukanStatus(rata2));

        sc.close();
    }

    public static double hitungRataRata(double[] hasilUji, int jumlahGagal) {
        double total = 0;
        int jumlahBerhasil = hasilUji.length - jumlahGagal;

        for (double nilai : hasilUji) {
            total += nilai;
        }

        if (jumlahBerhasil == 0) {
            return 0;
        }
        return total / jumlahBerhasil;
    }

    public static String tentukanStatus(double rata2) {
        return rata2 >= 20 ? "LAYAK" : "TIDAK LAYAK";
    }
}
