// Dikerjakan: Anggota 3 -> MATERI DOUBLY LINKED LIST (node buatan sendiri)
public class RiwayatTransaksi {

    private class TransaksiNode {
        Transaksi data;
        TransaksiNode next;
        TransaksiNode prev;

        TransaksiNode(Transaksi data) {
            this.data = data;
        }
    }

    private TransaksiNode head;
    private TransaksiNode tail;
    private int jumlah = 0;

    public void tambahRiwayat(Transaksi t) {
        if (t == null) {
            return;
        }
        TransaksiNode baru = new TransaksiNode(t);

        if (head == null) {
            // list kosong, node baru menjadi head dan tail
            head = baru;
            tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }
        jumlah++;
    }

     // menampilkan data dari depan ke belakang
    public void tampilMaju() {
        System.out.println("=== RIWAYAT TRANSAKSI (TERLAMA -> TERBARU) ===");
        if (head == null) {
            System.out.println("(Belum ada transaksi)");
            return;
        }
        TransaksiNode cur = head;
        while (cur != null) {
            System.out.println(cur.data);
            cur = cur.next;
        }
    }

    // menampilkan data dari belakang ke depan
    public void tampilMundur() {
        System.out.println("=== RIWAYAT TRANSAKSI (TERBARU -> TERLAMA) ===");
        if (tail == null) {
            System.out.println("(Belum ada transaksi)");
            return;
        }
        TransaksiNode cur = tail;
        while (cur != null) {
            System.out.println(cur.data);
            cur = cur.prev;
        }
    }

    // cari transaksi berdasarkan id
    public Transaksi cariTransaksi(int id){
        TransaksiNode cur = head;
        while(cur != null){
            if(cur.data.getId() == id){
                return cur.data;
            }
            cur = cur.next;
        }
        return null; // tidak ditemukan
    }

    public int getJumlahTransaksi() {
        return jumlah;
    }
}
