// Dikerjakan: Anggota 3
public class Transaksi {
    private int id;
    private double totalBelanja;
    private String ringkasan; // contoh: "Beras x2, Gula x1"
    private boolean diantar;
    private String tujuan;    // nama pelanggan jika diantar
    private int jarak;
    private double ongkir;

    public Transaksi(int id, double total, String ringkasan, boolean diantar,
                     String tujuan, int jarak, double ongkir) {
        this.id = id;
        this.totalBelanja = total;
        this.ringkasan = ringkasan;
        this.diantar = diantar;
        this.tujuan = tujuan;
        this.jarak = jarak;
        this.ongkir = ongkir;
    }

    public int getId() { return id; }
    public double getTotal() { return totalBelanja + ongkir; }

    public String toString() {
        String s = "Transaksi #" + id + "\n"
            + ringkasan
            + "Total Belanja: Rp" + totalBelanja + "\n";
        if (diantar) {
            s += "Diantar ke: " + tujuan + "\n"
                + "Harga Ongkir: Rp7.000/km\n"
                + "Jarak: " + jarak + " km\n"
                + "Total Ongkir: Rp" + ongkir + "\n";
        }
        return s + "Total: Rp" + getTotal();
    }
}
