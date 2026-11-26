package Jobsheet12.Soal.Percobaan3.Soal4;

import java.util.Scanner;

public class KafeNoAbsen {
    public static void Menu(String namaPelanggan, boolean isMember) {
        System.out.println("Selamat datang, " + namaPelanggan + "!");

        if (isMember) {
            System.out.println("Anda adalah member, dapatkan diskon 10% untuk setiap pembelian!");
        }

        System.out.println("===== MENU RESTO KAFE =====");
        System.out.println("1. Kopi Hitam - Rp 15,000");
        System.out.println("2. Cappuccino - Rp 20,000");
        System.out.println("3. Latte - Rp 22,000");
        System.out.println("4. Teh Tarik - Rp 12,000");
        System.out.println("5. Roti Bakar - Rp 10,000");
        System.out.println("6. Mie Goreng - Rp 18,000");
        System.out.println("==========================");
        System.out.println("Silakan pilih menu yang Anda inginkan.");
    }

    public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
        return hargaTotal;
    }

    public static int hitungDiskon(int total, String kodePromo, boolean isMember) {
        int persenDiskon = 0;

        if (kodePromo.equals("DISKON50")) {
            persenDiskon = 50;
        } else if (kodePromo.equals("DISKON30")) {
            persenDiskon = 30;
        } else {
            System.out.println("Kode promo invalid");
        }

        if (isMember) {
            persenDiskon += 10;
        }

        return total * persenDiskon / 100;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Masukkan nama pelanggan: ");
        String nama = sc.nextLine();
        System.out.print("Apakah member? (y/n): ");
        boolean isMember = sc.next().equalsIgnoreCase("y");
        Menu(nama, isMember);

        int totalKeseluruhan = 0;
        String pesanLagi = "y";

        while (pesanLagi.equalsIgnoreCase("y")) {
            System.out.print("\nMasukkan nomor menu yang ingin Anda pesan: ");
            int pilihanMenu = sc.nextInt();

            if (pilihanMenu < 1 || pilihanMenu > 6) {
                System.out.println("Menu tidak tersedia");
                continue;
            }

            System.out.print("Masukkan jumlah item yang ingin dipesan: ");
            int banyakItem = sc.nextInt();

            totalKeseluruhan += hitungTotalHargaNoAbsen(pilihanMenu, banyakItem);

            System.out.print("Pesan menu lain? (y/n): ");
            pesanLagi = sc.next();
        }

        System.out.print("\nMasukkan kode promo (ketik - jika tidak ada): ");
        String kodePromo = sc.next();

        int diskon = hitungDiskon(totalKeseluruhan, kodePromo, isMember);
        int totalBayar = totalKeseluruhan - diskon;

        System.out.println("Total harga         : Rp" + totalKeseluruhan);
        System.out.println("Besar diskon        : Rp" + diskon);
        System.out.println("Total yang dibayar  : Rp" + totalBayar);
        sc.close();
    }
}
