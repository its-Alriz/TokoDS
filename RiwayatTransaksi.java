// Dikerjakan: Anggota 3 -> MATERI DOUBLY LINKED LIST (node buatan sendiri)
public class RiwayatTransaksi {

    private class TrxNode {
        Transaksi data;
        TrxNode next;
        TrxNode prev;

        TrxNode(Transaksi data) {
            this.data = data;
        }
    }

    private TrxNode head;
    private TrxNode tail;
    private int jumlah = 0;

    public void tambahRiwayat(Transaksi t) {
        if (t == null) {
            return;
        }
        TrxNode baru = new TrxNode(t);

        if (head == null) {
            head = baru;
            tail = baru;
        } else {
            tail.next = baru;
            baru.prev = tail;
            tail = baru;
        }
        jumlah++;
    }

    public void tampilMaju() {
        System.out.println("=== RIWAYAT TRANSAKSI (TERLAMA -> TERBARU) ===");
        if (head == null) {
            System.out.println("(Belum ada transaksi)");
            return;
        }
        TrxNode curr = head;
        int nomor = 1;
        while (curr != null) {
            System.out.println(nomor + ". " + curr.data);
            curr = curr.next;
            nomor++;
        }
    }

    public void tampilMundur() {
        System.out.println("=== RIWAYAT TRANSAKSI (TERBARU -> TERLAMA) ===");
        if (tail == null) {
            System.out.println("(Belum ada transaksi)");
            return;
        }
        TrxNode curr = tail;
        int nomor = 1;
        while (curr != null) {
            System.out.println(nomor + ". " + curr.data);
            curr = curr.prev;
            nomor++;
        }
    }

    public int getJumlah() {
        return jumlah;
    }
}
