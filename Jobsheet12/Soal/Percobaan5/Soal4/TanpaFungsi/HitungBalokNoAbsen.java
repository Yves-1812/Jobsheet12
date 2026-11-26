package Jobsheet12.Soal.Percobaan5.Soal4.TanpaFungsi;

public class HitungBalokNoAbsen {
    public static void main(String[] args) {
        int p1 = 4, l1 = 3, t1 = 5;
        int luasPermukaan1 = 2 * ((p1 * l1) + (p1 * t1) + (l1 * t1));
        int volume1 = p1 * l1 * t1;
        System.out.println("Balok 1");
        System.out.println("Luas Permukaan = " + luasPermukaan1);
        System.out.println("Volume = " + volume1);

        int p2 = 10, l2 = 6, t2 = 2;
        int luasPermukaan2 = 2 * ((p2 * l2) + (p2 * t2) + (l2 * t2));
        int volume2 = p2 * l2 * t2;
        System.out.println("Balok 2");
        System.out.println("Luas Permukaan = " + luasPermukaan2);
        System.out.println("Volume = " + volume2);

        int p3 = 8, l3 = 8, t3 = 8;
        int luasPermukaan3 = 2 * ((p3 * l3) + (p3 * t3) + (l3 * t3));
        int volume3 = p3 * l3 * t3;
        System.out.println("Balok 3");
        System.out.println("Luas Permukaan = " + luasPermukaan3);
        System.out.println("Volume = " + volume3);
    }
}
