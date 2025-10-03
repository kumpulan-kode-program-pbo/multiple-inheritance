public class Bebek implements Terbang, Berenang {
    public String nama;
    private int umur;
    private String warna;

    public Bebek(String nama, int umur, String warna) {
        this.nama = nama;
        this.umur = umur;
        this.warna = warna;
    }

    public void bersuara() {
        System.out.println("Bebek berbunyi kwek-kwek.");
    }

    @Override
    public void terbang() {
        System.out.println("Bebek terbang rendah.");
    }

    @Override
    public void berenang() {
        System.out.println("Bebek berenang di danau.");
    }

    public int getUmur() {
        return umur;
    }

    public String getWarna() {
        return warna;
    }
}
