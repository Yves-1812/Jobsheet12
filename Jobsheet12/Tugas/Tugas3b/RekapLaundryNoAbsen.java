package Jobsheet12.Tugas.Tugas3b;

import java.util.Scanner;

public class RekapLaundryNoAbsen {
    static Scanner sc = new Scanner(System.in);

    static void inputData(int[][] data, String[] namaLayanan, String[] namaHari) {
        for (int i = 0; i < data.length; i++) {
            System.out.println("\nLayanan: " + namaLayanan[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.print("Berat cucian " + namaHari[j] + " (kg): ");
                data[i][j] = sc.nextInt();
            }
        }
    }

    static void tampilData(int[][] data, String[] namaLayanan, int[] harga, String[] namaHari) {
        System.out.println("\nREKAP BERAT CUCIAN (kg)");
        System.out.printf("%-15s %10s", "Layanan", "Harga/kg");
        for (String hari : namaHari) {
            System.out.printf(" %10s", hari);
        }
        System.out.println();

        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s %10d", namaLayanan[i], harga[i]);
            for (int j = 0; j < data[i].length; j++) {
                System.out.printf(" %10d", data[i][j]);
            }
            System.out.println();
        }
    }

    static int totalPerLayanan(int[][] data, int idxLayanan) {
        int total = 0;
        for (int j = 0; j < data[idxLayanan].length; j++) {
            total += data[idxLayanan][j];
        }
        return total;
    }

    static void tampilLayananTertinggi(int[][] data, String[] namaLayanan) {
        int idxTertinggi = 0;
        for (int i = 1; i < data.length; i++) {
            if (totalPerLayanan(data, i) > totalPerLayanan(data, idxTertinggi)) {
                idxTertinggi = i;
            }
        }
        System.out.println("\nLayanan dengan total cucian tertinggi: " + namaLayanan[idxTertinggi]
                + " (" + totalPerLayanan(data, idxTertinggi) + " kg)");
    }

    static int hariTersibuk(int[][] data) {
        int idxHari = 0;
        int totalTerbesar = 0;
        for (int j = 0; j < data[0].length; j++) {
            int totalHari = 0;
            for (int i = 0; i < data.length; i++) {
                totalHari += data[i][j];
            }
            if (totalHari > totalTerbesar) {
                totalTerbesar = totalHari;
                idxHari = j;
            }
        }
        return idxHari;
    }

    static void tampilPendapatan(int[][] data, String[] namaLayanan, int[] harga) {
        int totalPendapatan = 0;
        System.out.println("\nPENDAPATAN SETIAP LAYANAN");
        for (int i = 0; i < data.length; i++) {
            int pendapatan = totalPerLayanan(data, i) * harga[i];
            totalPendapatan += pendapatan;
            System.out.printf("%-15s : Rp%,d%n", namaLayanan[i], pendapatan);
        }
        System.out.printf("Total Pendapatan : Rp%,d%n", totalPendapatan);
    }

    public static void main(String[] args) {
        System.out.print("Masukkan jumlah layanan: ");
        int jumlahLayanan = sc.nextInt();
        System.out.print("Masukkan jumlah hari: ");
        int jumlahHari = sc.nextInt();
        sc.nextLine();

        if (jumlahLayanan <= 0 || jumlahHari <= 0) {
            System.out.println("Jumlah layanan dan jumlah hari harus lebih dari 0.");
            return;
        }

        String[] namaLayanan = new String[jumlahLayanan];
        int[] harga = new int[jumlahLayanan];
        String[] namaHari = new String[jumlahHari];
        int[][] data = new int[jumlahLayanan][jumlahHari];

        for (int i = 0; i < jumlahLayanan; i++) {
            System.out.print("Nama layanan ke-" + (i + 1) + ": ");
            namaLayanan[i] = sc.nextLine();
            System.out.print("Harga per kg: Rp");
            harga[i] = sc.nextInt();
            sc.nextLine();
        }

        for (int j = 0; j < jumlahHari; j++) {
            namaHari[j] = "Hari ke-" + (j + 1);
        }

        inputData(data, namaLayanan, namaHari);
        tampilData(data, namaLayanan, harga, namaHari);

        System.out.println("\nTOTAL BERAT PER LAYANAN");
        for (int i = 0; i < data.length; i++) {
            System.out.printf("%-15s : %d kg%n", namaLayanan[i], totalPerLayanan(data, i));
        }

        tampilLayananTertinggi(data, namaLayanan);
        System.out.println("Hari tersibuk: " + namaHari[hariTersibuk(data)]);
        tampilPendapatan(data, namaLayanan, harga);

        sc.close();
    }
}
