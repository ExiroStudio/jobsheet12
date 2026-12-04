package jobsheet12;

import java.util.Scanner;

public class Internet30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double[] hasilUji = new double[5];
        int jumlahGagal = 0;
        
        for (int i = 0; i < hasilUji.length; i++) {
            System.out.print("Uji ke-" + (i + 1) + " (Mbps): ");
            hasilUji[i] = sc.nextDouble();
            if (hasilUji[i] == 0) {
                jumlahGagal++;
            }
        }
    }
}
