package Jobsheet12.Soal.Percobaan5.Soal4.DenganFungsi;

public class HitungBalokNoAbsen {
    static int hitungLuas(int pjg, int lb) {
        int Luas = pjg * lb;
        return Luas;
    }

    static int hitungVolume(int tinggi, int a, int b) {
        int volume = hitungLuas(a, b) * tinggi;
        return volume;
    }

    static int hitungLuasPermukaanBalok(int p, int l, int t) {
        return 2 * (hitungLuas(p, l) + hitungLuas(p, t) + hitungLuas(l, t));
    }

    public static void main(String[] args) {
        System.out.println("Balok 1");
        System.out.println("Luas Permukaan = " + hitungLuasPermukaanBalok(4, 3, 5));
        System.out.println("Volume = " + hitungVolume(5, 4, 3));

        System.out.println("Balok 2");
        System.out.println("Luas Permukaan = " + hitungLuasPermukaanBalok(10, 6, 2));
        System.out.println("Volume = " + hitungVolume(2, 10, 6));

        System.out.println("Balok 3");
        System.out.println("Luas Permukaan = " + hitungLuasPermukaanBalok(8, 8, 8));
        System.out.println("Volume = " + hitungVolume(8, 8, 8));
    }
}
