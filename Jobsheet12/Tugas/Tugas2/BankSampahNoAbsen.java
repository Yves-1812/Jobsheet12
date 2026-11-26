package Jobsheet12.Tugas.Tugas2;

import java.util.Scanner;

public class BankSampahNoAbsen {
    static Scanner sc = new Scanner(System.in);

    static double[] inputSetoran(int n) {
        double[] setoran = new double[n];
        for (int i = 0; i < n; i++) {
            System.out.print("Berat setoran nasabah ke-" + (i + 1) + " (kg): ");
            setoran[i] = sc.nextDouble();
        }
        return setoran;
    }

    static void tampilSetoran(double[] setoran) {
        System.out.println("\nData Setoran Nasabah");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d: %.2f kg%n", i + 1, setoran[i]);
        }
    }

    static double totalSetoran(double[] setoran) {
        double total = 0;
        for (double berat : setoran) {
            total += berat;
        }
        return total;
    }

    static double hitungSaldo(double berat, double hargaPerKg) {
        return berat * hargaPerKg;
    }

    static int nasabahTerbanyak(double[] setoran) {
        int indeks = 0;
        for (int i = 1; i < setoran.length; i++) {
            if (setoran[i] > setoran[indeks]) {
                indeks = i;
            }
        }
        return indeks;
    }

    public static void main(String[] args) {
        int n;
        do {
            System.out.print("Masukkan jumlah nasabah: ");
            n = sc.nextInt();
        } while (n <= 0);

        double[] setoran = inputSetoran(n);
        tampilSetoran(setoran);

        System.out.printf("%nTotal setoran seluruh nasabah: %.2f kg%n", totalSetoran(setoran));

        System.out.println("\nSaldo Nasabah (Rp3.000 per kg)");
        for (int i = 0; i < setoran.length; i++) {
            System.out.printf("Nasabah ke-%d: Rp%,.0f%n", i + 1, hitungSaldo(setoran[i], 3000));
        }

        int terbanyak = nasabahTerbanyak(setoran);
        System.out.printf("%nSetoran terbesar: Nasabah ke-%d (%.2f kg)%n", terbanyak + 1, setoran[terbanyak]);

        sc.close();
    }
}
