import java.util.LinkedList;

public class ProdukHashTable {
    private int ukuran;
    private LinkedList<Produk>[] tabel;

    @SuppressWarnings("unchecked")
    public ProdukHashTable(int ukuran) {
        if (ukuran <= 0) {
            throw new IllegalArgumentException("Ukuran tabel harus lebih besar dari 0");
        }
        this.ukuran = ukuran;
        this.tabel = new LinkedList[ukuran];
        for (int i = 0; i < ukuran; i++) {
            this.tabel[i] = new LinkedList<>();
        }
    }

    private int hash(int kode) {
        return Math.abs(kode) % ukuran;
    }

    public void put(Produk p) {
        if (p == null) {
            return;
        }
        int idx = hash(p.getKode());
        LinkedList<Produk> bucket = tabel[idx];


        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).getKode() == p.getKode()) {
                bucket.set(i, p);
                return;
            }
        }

        bucket.add(p);
    }

    public Produk get(int kode) {
        int idx = hash(kode);
        for (Produk p : tabel[idx]) {
            if (p.getKode() == kode) {
                return p;
            }
        }
        return null;
    }

    public boolean remove(int kode) {
        int idx = hash(kode);
        LinkedList<Produk> bucket = tabel[idx];
        for (int i = 0; i < bucket.size(); i++) {
            if (bucket.get(i).getKode() == kode) {
                bucket.remove(i);
                return true;
            }
        }
        return false;
    }

    public void tampilTabel() {
        System.out.println("=== ISI PRODUK HASH TABLE (CHAINING) ===");
        for (int i = 0; i < ukuran; i++) {
            System.out.print("Bucket [" + i + "]: ");
            if (tabel[i].isEmpty()) {
                System.out.println("(kosong)");
            } else {
                for (int j = 0; j < tabel[i].size(); j++) {
                    System.out.print(tabel[i].get(j));
                    if (j < tabel[i].size() - 1) {
                        System.out.print(" -> ");
                    }
                }
                System.out.println();
            }
        }
    }
}
