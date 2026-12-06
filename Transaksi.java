public class Transaksi {
    private int id;
    private double total;
    private String ringkasan; //cth: "2x Indomie, 1x es teh"
    private boolean diantar;
    private String tujuan;    // nama pelanggan jika diantar

    public Transaksi(int id, double total, String ringkasan, boolean diantar, String tujuan) {
        this.id = id;
        this.total = total;
        this.ringkasan = ringkasan;
        this.diantar = diantar;
        this.tujuan = tujuan;
    }

    public int getId() { return id; }
    public double getTotal() { return total; }

    public String toString() {
        String s = "Transaksi #" + id + " | " + ringkasan + " | Total: Rp" + total;
        if (diantar) s = s + " | Diantar ke: " + tujuan;
        return s;
    }
}
