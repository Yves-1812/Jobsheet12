package Jobsheet12.Soal.Percobaan5.Soal3;

public class UrutanArgumen {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungKembalian(int uangBayar, int totalHarga) {
        return uangBayar - totalHarga;
    }

    public static void main(String[] args) {
        int p = 4, l = 3, t = 5;

        System.out.println("hitungVolume(t, p, l) = " + hitungVolume(t, p, l));
        System.out.println("hitungVolume(p, l, t) = " + hitungVolume(p, l, t));

        System.out.println("hitungKembalian(50000, 35000) = " + hitungKembalian(50000, 35000));
        System.out.println("hitungKembalian(35000, 50000) = " + hitungKembalian(35000, 50000));
    }
}
