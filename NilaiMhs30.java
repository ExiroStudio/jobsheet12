package jobsheet12;

import java.util.Scanner;

public class NilaiMhs30 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String next = "";
        do {
            next = "";

            System.out.println("Tambah mahasiswa? (y/t)");
            next = sc.nextLine();
        } while (next.equalsIgnoreCase("y"));
        sc.close();
    }
}
