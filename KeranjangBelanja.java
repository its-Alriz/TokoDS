// Dikerjakan: Anggota 3 -> MATERI SINGLY LINKED LIST (node buatan sendiri)
public class KeranjangBelanja {

    private class ItemNode {
        Produk produk;
        int qty;
        ItemNode next;

        ItemNode(Produk produk, int qty) {
            this.produk = produk;
            this.qty = qty;
            this.next = null;
        }
    }

    private ItemNode head;

    public void tambahItem(Produk p, int qty) {
        if (p == null || qty <= 0) {
            return;
        }

        if (head == null) {
            head = new ItemNode(p, qty);
            return;
        }

        ItemNode cur = head;
        ItemNode prev = null;

        while (cur != null) {
            if (cur.produk.getKode() == p.getKode()) {
                cur.qty += qty;
                return;
            }
            prev = cur;
            cur = cur.next;
        }

        prev.next = new ItemNode(p, qty);
    }

    public boolean hapusItem(int kode) {
        if (head == null) {
            return false;
        }

        if (head.produk.getKode() == kode) {
            head = head.next;
            return true;
        }

        ItemNode prev = head;
        ItemNode cur = head.next;

        while (cur != null) {
            if (cur.produk.getKode() == kode) {
                prev.next = cur.next;
                return true;
            }
            prev = cur;
            cur = cur.next;
        }

        return false;
    }

    public double hitungTotal() {
        double total = 0;
        ItemNode cur = head;
        while (cur != null) {
            total += cur.produk.getHarga() * cur.qty;
            cur = cur.next;
        }
        return total;
    }

    public boolean kosong() {
        return head == null;
    }

    public void tampil() {
        if (head == null) {
            System.out.println("(keranjang kosong)");
            return;
        }
        ItemNode cur = head;
        while (cur != null) {
            System.out.println(cur.produk.getNama() + " x" + cur.qty
                + " = Rp" + (cur.produk.getHarga() * cur.qty));
            cur = cur.next;
        }
    }

    // Dipakai checkout: kurangi stok semua produk di keranjang, lalu kosongkan
    public String checkoutDanRingkas() {
        if (head == null) {
            return "Keranjang kosong, tidak ada item untuk di-checkout.";
        }

        // 1. Cek stok semua item dulu agar tidak setengah jalan jika ada yang kurang
        ItemNode cur = head;
        while (cur != null) {
            if (cur.produk.getStok() < cur.qty) {
                return "Checkout gagal: stok " + cur.produk.getNama()
                    + " tidak cukup (tersisa " + cur.produk.getStok()
                    + ", diminta " + cur.qty + ").";
            }
            cur = cur.next;
        }

        // 2. Kurangi stok dan susun ringkasan
        StringBuilder sb = new StringBuilder();
        double totalBayar = 0;
        cur = head;

        while (cur != null) {
            int stokBaru = cur.produk.getStok() - cur.qty;
            cur.produk.setStok(stokBaru);

            double subtotal = cur.produk.getHarga() * cur.qty;
            totalBayar += subtotal;

            sb.append("- ")
              .append(cur.produk.getNama())
              .append(" x")
              .append(cur.qty)
              .append(" = Rp")
              .append(subtotal)
              .append("\n");

            cur = cur.next;
        }

        sb.append("Total: Rp").append(totalBayar);

        // 3. Kosongkan keranjang
        head = null;

        return sb.toString();
    }
}
