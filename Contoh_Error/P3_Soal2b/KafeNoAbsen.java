public class KafeNoAbsen {
    public static int hitungTotalHargaNoAbsen(int pilihanMenu, int banyakItem) {
        int[] hargaItems = {15000, 20000, 22000, 12000, 10000, 18000};

        int hargaTotal = hargaItems[pilihanMenu - 1] * banyakItem;
    }

    public static void main(String[] args) {
        int totalBayar = hitungTotalHargaNoAbsen(1, 2);
        System.out.println("Total harga untuk pesanan Anda: Rp" + totalBayar);
    }
}
