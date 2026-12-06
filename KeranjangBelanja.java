public class KeranjangBelanja{

    private class ItemNode{
        Produk produk;
    int jumlah;
    itemNode next;
    itemNode(Produk produk, int jumlah){
        this.produk = produk;
        this.jumlah = jumlah;
        this.next = null;
    }
}
private itemNode head;
public void tambahitem(Produk p, int jumlah){
    if(jumlah <= 0){
        System.out.println("Jumlah pembelian minimal 1");
        return;
    }
    // 1. Cari dulu apakah produk sudah ada di keranjang (bandingkan kode)
    itemNode cur = head;
    while(cur != null){
        if(cur.produk.getKode() == p.getKode()){
            cur.jumlah = cur.jumlah + jumlah; // sudah ada, cukup tambah jumlah
            return;
        }
        cur = cur.next;
    }
    //2. belum ada , buat node baru dan sambung di akhir list
    itemNode baru = new itemNode(p, jumlah);
    if(head == null){
        head = baru; // keranjang masih kosong
    } else {
        itemNode current = head;
       while(akhir.next != null){
            akhir = akhir.next; // jalan sampai node terakhir
        }
        akhir.next = baru;
    }
}
public boolean hapusItem(int kode){
    if(head == null){
        return false; // keranjang kosong
    }
    //kasus 1: yang dihapus adalah node pertama (head)
    if(head.produk.getKode() == kode){
        head = head.next;
        return true;
    }
    //kasus 2: yang dihapus ada di tengah / akhir
    itemNode sebelum = head;
    while(sebelum.next != null){
        if(sebelum.next.produk.getKode() == kode){
            sebelum.next = sebelum.next.next; // lewati node yang dihapus
            return true;
        }
        sebelum = sebelum.next;
    }
    return false; // tidak ditemukan
}
public double hitungTotal(){
    double total = 0;
    itemNode cur = head;
    while(cur != null){
        total = total + cur.produk.getHarga() * cur.jumlah;
        cur = cur.next;
    }
    return total;
}
public bolean isEmpty(){
    return head == null;
}
public void tampil(){
    if(head == null){
        System.out.println("Keranjang belanja kosong");
        return;
    }
    itemNode cur = head;
    while(cur != null){
        System.out.println(cur.produk.getNama() + " x " + cur.jumlah + " = Rp" + (cur.produk.getHarga() * cur.jumlah));
        cur = cur.next;
    }
}
//proses chekout: kurangi stok semua barang yg ada di keranjang belanja
//setelah itu kosongkan keranjang blnja
//return total belanja, setelah itu jika keranjang kosong,chekout tidak bisa dilakukan
public string checkoutDanRingkasan(){
    if(isEmpty()){
        return "Keranjang belanja kosong, tidak bisa checkout";
    }
    //cek semua stok
    itemNode cur = head;
    while(cur != null){
        if(cur.produk.getStok() < cur.jumlah){
         system.out.println("Stok " + cur.produk.getNama() + " tidak cukup(sisa " + cur.produk.getStok() + ", diminta " + cur.jumlah + ")");
         return "";
        }
        cur = cur.next; 
    }
    //semua cukup, kurangi stok semua produk di keranjang
    string ringkasan = "";
    cur = head;
    while(cur != null){
        cur.produk.setStok(cur.produk.getStok() - cur.jumlah);
        if(!ringkasan.equals("")){
            ringkasan = ringkasan + ", ";
        }
        ringkasan = ringkasan + cur.produk.getNama() + " x" + cur.jumlah;
        cur = cur.next;
    }
    //kosongkan keranjang belanja
    head = null;
    return ringkasan;
}
}
