public class PengunjungCafeNoAbsen {
    static void daftarPengunjung(String... namaPengunjung, int... nomorMeja) {
        System.out.println("Daftar Nama Pengunjung:");
        for (String nama : namaPengunjung) {
            System.out.println("- " + nama);
        }
    }

    public static void main(String[] args) {
        System.out.println("Uji deklarasi varargs");
    }
}
