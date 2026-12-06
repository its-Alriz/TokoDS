// Dikerjakan: Anggota 3 -> MATERI SINGLY LINKED LIST (node buatan sendiri)
public class KeranjangBelanja {

    private class ItemNode {
        Produk produk;
        int jumlah;
        ItemNode next;

        ItemNode(Produk produk, int jumlah) {
            this.produk = produk;
            this.jumlah = jumlah;
            this.next = null;
        }
    }

    private ItemNode head;

    public void tambahItem(Produk p, int jumlah) {
        if (p == null || jumlah <= 0) {
            return;
        }

        if (head == null) {
            head = new ItemNode(p, jumlah);
            return;
        }

        ItemNode cur = head;

        while (cur != null) {
            if (cur.produk.getKode() == p.getKode()) {
                cur.jumlah += jumlah;
                return;
            }
            cur = cur.next;
        }
        //2. belum ada , buat node baru dan sambung di akhir list
        ItemNode baru = new ItemNode(p, jumlah);
        if(head == null){
            head = baru; // keranjang masih kosong
        } else {
            ItemNode current = head;
            while(current.next != null){
                 current = current.next; // jalan sampai node terakhir
                }
            current.next = baru;    
        }
    }

    public boolean hapusItem(int kode) {
        if (head == null) {
            return false; // keranjang kosong
        }
        //kasus 1: yang dihapus adalah node pertama (head)
        if (head.produk.getKode() == kode) {
            head = head.next;
            return true;
        }

        ItemNode sebelum = head;

        //kasus 2: yang dihapus ada di tengah / akhir
        while (sebelum.next != null) {
            if (sebelum.next.produk.getKode() == kode) {
                sebelum.next = sebelum.next.next; // lewati node yang dihapus
                return true;
            }
            sebelum = sebelum.next;
        }
        return false; // tidak ditemukan
    }

    public double hitungTotal() {
        double total = 0;
        ItemNode cur = head;
        while (cur != null) {
            total += cur.produk.getHarga() * cur.jumlah;
            cur = cur.next;
        }
        return total;
    }

    public boolean isEmpty() {
        return head == null;
    }

    public void tampil() {
        if (head == null) {
            System.out.println("(keranjang kosong)");
            return;
        }
        ItemNode cur = head;
        while (cur != null) {
            System.out.println(cur.produk.getNama() + " x" + cur.jumlah
                + " = Rp" + (cur.produk.getHarga() * cur.jumlah));
            cur = cur.next;
        }
    }

    // Dipakai checkout: kurangi stok semua produk di keranjang, lalu kosongkan
    //setelah itu kosongkan keranjang blnja
    //return total belanja, setelah itu jika keranjang kosong,chekout tidak bisa dilakukan
    public String checkoutDanRingkas() {
        if (isEmpty()) {
            return "Keranjang kosong, tidak ada item untuk di-checkout.";
        }

        // 1. Cek stok semua item dulu agar tidak setengah jalan jika ada yang kurang
        ItemNode cur = head;
        while (cur != null) {
            if (cur.produk.getStok() < cur.jumlah) {
                System.out.println("Stok " + cur.produk.getNama() + " tidak cukup(sisa " + cur.produk.getStok() + ", diminta " + cur.jumlah + ")");
                return "";
            }
            cur = cur.next;
        }

        // 2. Kurangi stok dan susun ringkasan
        String ringkasan = "";
        cur = head;
        while (cur != null) {
            cur.produk.setStok(cur.produk.getStok() - cur.jumlah);
            if(!ringkasan.equals("")){
            ringkasan = ringkasan + ", ";
            }
            ringkasan = ringkasan + cur.produk.getNama() + " x" + cur.jumlah;
            cur = cur.next;
        }
        // 3. Kosongkan keranjang
        head = null;
        return ringkasan;
    }
}
