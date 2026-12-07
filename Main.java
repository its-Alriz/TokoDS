import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Scanner;

// Dikerjakan: Anggota 1 (hanya A1 yang mengedit Main)
public class Main {
    static Scanner in = new Scanner(System.in);
    static ProdukManager manager = new ProdukManager();
    static ProdukBST bst = new ProdukBST();
    static ProdukHashTable hash = new ProdukHashTable(11);
    static KeranjangBelanja keranjang = new KeranjangBelanja();
    static RiwayatTransaksi riwayat = new RiwayatTransaksi();
    static PetaPengantaran peta = new PetaPengantaran();
    static int idTransaksi = 1;

    static int bacaInt(String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = in.nextLine();
            try {
                return Integer.parseInt(s.trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
            }
        }
    }

    static int bacaPilihan(String pesan, int minimum, int maksimum) {
        while (true) {
            int nilai = bacaInt(pesan);
            if (nilai >= minimum && nilai <= maksimum) return nilai;
            System.out.println("Pilihan harus antara " + minimum + " dan " + maksimum + ".");
        }
    }

    static double bacaDouble(String pesan) {
        while (true) {
            System.out.print(pesan);
            String s = in.nextLine();
            try {
                return Double.parseDouble(s.trim());
            } catch (NumberFormatException e) {
                System.out.println("Input harus angka!");
            }
        }
    }

    static String bacaTeks(String pesan) {
        while (true) {
            System.out.print(pesan);
            String teks = in.nextLine().trim();
            if (!teks.isEmpty()) return teks;
            System.out.println("Input tidak boleh kosong!");
        }
    }

    public static void main(String[] args) {
        int pilih = -1;
        while (pilih != 0) {
            System.out.println("\n=== SISTEM TOKO ===");
            System.out.println("1. Menu Admin");
            System.out.println("2. Menu Kasir");
            System.out.println("3. Menu Pengantaran (Graf)");
            System.out.println("0. Keluar");
            pilih = bacaPilihan("Pilih: ", 0, 3);
            if (pilih == 1) menuAdmin();
            else if (pilih == 2) menuKasir();
            else if (pilih == 3) menuPengantaran();
        }
        System.out.println("Terima kasih!");
    }

    static void menuAdmin() {
        int pilih = -1;
        while (pilih != 0) {
            System.out.println("\n--- ADMIN ---");
            System.out.println("1. Tambah produk");
            System.out.println("2. Lihat semua produk");
            System.out.println("3. Urutkan produk (Collections)");
            System.out.println("4. Demo Sorting & Searching");
            System.out.println("5. Lihat BST (traversal, tinggi, min/max)");
            System.out.println("6. Lihat tabel Hash");
            System.out.println("0. Kembali");
            pilih = bacaPilihan("Pilih: ", 0, 6);
            if (pilih == 1) tambahProduk();
            else if (pilih == 2) manager.tampilSemua();
            else if (pilih == 3) menuUrutkanProduk();
            else if (pilih == 4) menuDemoSorterSearcher();
            else if (pilih == 5) tampilBST();
            else if (pilih == 6) hash.tampilTabel();
        }
    }

    static void tambahProduk() {
        int kode = bacaPilihan("Kode (bilangan positif): ", 1, Integer.MAX_VALUE);
        if (manager.kodeSudahAda(kode)) {
            System.out.println("Kode sudah dipakai!");
            return;
        }
        String nama = bacaTeks("Nama: ");
        String kat = bacaTeks("Kategori: ");
        double harga;
        while (true) {
            harga = bacaDouble("Harga (tidak boleh negatif): ");
            if (!Double.isNaN(harga) && !Double.isInfinite(harga) && harga >= 0) break;
            System.out.println("Harga harus berupa angka valid dan tidak negatif.");
        }
        int stok = bacaPilihan("Stok (tidak boleh negatif): ", 0, Integer.MAX_VALUE);

        Produk p = new Produk(kode, nama, kat, harga, stok);
        manager.tambah(p);  // ArrayList + TreeSet (A1)
        bst.insert(p);      // BST (A5)
        hash.put(p);        // Hash (A4)
        System.out.println("Produk ditambahkan.");
    }

    static void menuUrutkanProduk() {
        int pilih;
        do {
            System.out.println("\n--- SORTING COLLECTIONS ---");
            System.out.println("1. Urutkan berdasarkan harga");
            System.out.println("2. Urutkan berdasarkan nama");
            System.out.println("3. Urutkan berdasarkan stok");
            System.out.println("4. Tampilkan kategori");
            System.out.println("0. Kembali");
            pilih = bacaPilihan("Pilih: ", 0, 4);
            if (pilih == 1) manager.urutkanHarga();
            else if (pilih == 2) manager.urutkanNama();
            else if (pilih == 3) manager.urutkanStok();
            else if (pilih == 4) manager.tampilKategori();
            if (pilih >= 1 && pilih <= 3) manager.tampilSemua();
        } while (pilih != 0);
    }

    static void menuDemoSorterSearcher() {
        int pilih;
        do {
            System.out.println("\n--- DEMO SORTING & SEARCHING ---");
            System.out.println("1. Bubble sort (harga)");
            System.out.println("2. Insertion sort (harga)");
            System.out.println("3. Selection sort (harga)");
            System.out.println("4. Shell sort (harga)");
            System.out.println("5. Quick sort (harga)");
            System.out.println("6. Sequential search kode");
            System.out.println("7. Binary search kode");
            System.out.println("8. Sequential search nama");
            System.out.println("0. Kembali");
            pilih = bacaPilihan("Pilih: ", 0, 8);
            if (pilih >= 1 && pilih <= 5) demoSorting(pilih);
            else if (pilih == 6) cariSequentialKode();
            else if (pilih == 7) cariBinaryKode();
            else if (pilih == 8) cariSequentialNama();
        } while (pilih != 0);
    }

    static Produk[] salinProduk() {
        return manager.getDaftar().toArray(new Produk[manager.getDaftar().size()]);
    }

    static void demoSorting(int algoritma) {
        Produk[] data = salinProduk();
        if (data.length == 0) {
            System.out.println("(belum ada produk)");
            return;
        }
        if (algoritma == 1) Sorter.bubbleSort(data);
        else if (algoritma == 2) Sorter.insertionSort(data);
        else if (algoritma == 3) Sorter.selectionSort(data);
        else if (algoritma == 4) Sorter.shellSort(data);
        else Sorter.quickSort(data, 0, data.length - 1);
        for (int i = 0; i < data.length; i++) System.out.println(data[i]);
    }

    static void cariSequentialKode() {
        Produk[] data = salinProduk();
        int index = Searcher.sequentialSearchKode(data, bacaInt("Kode yang dicari: "));
        tampilHasilPencarian(data, index);
    }

    static void cariBinaryKode() {
        Produk[] data = salinProduk();
        Collections.sort(Arrays.asList(data), new Comparator<Produk>() {
            public int compare(Produk a, Produk b) {
                if (a.getKode() < b.getKode()) return -1;
                if (a.getKode() > b.getKode()) return 1;
                return 0;
            }
        });
        int index = Searcher.binarySearchKode(data, bacaInt("Kode yang dicari: "));
        tampilHasilPencarian(data, index);
    }

    static void cariSequentialNama() {
        Produk[] data = salinProduk();
        int index = Searcher.sequentialSearchNama(data, bacaTeks("Nama yang dicari: "));
        tampilHasilPencarian(data, index);
    }

    static void tampilHasilPencarian(Produk[] data, int index) {
        if (index < 0) System.out.println("Produk tidak ditemukan.");
        else System.out.println(data[index]);
    }

    static void tampilBST() {
        System.out.println("Inorder:");
        bst.inorder();
        System.out.println("Preorder:");
        bst.preorder();
        System.out.println("Postorder:");
        bst.postorder();
        System.out.println("Tinggi: " + bst.tinggi());
        Produk minimum = bst.min();
        Produk maksimum = bst.max();
        System.out.println("Kode minimum: " + (minimum == null ? "(kosong)" : minimum.getKode()));
        System.out.println("Kode maksimum: " + (maksimum == null ? "(kosong)" : maksimum.getKode()));
    }

    static void menuKasir() {
        int pilih = -1;
        while (pilih != 0) {
            System.out.println("\n--- KASIR ---");
            System.out.println("1. Cari produk (kode)");
            System.out.println("2. Tambah ke keranjang");
            System.out.println("3. Lihat keranjang");
            System.out.println("4. Hapus dari keranjang");
            System.out.println("5. Checkout");
            System.out.println("6. Riwayat transaksi");
            System.out.println("0. Kembali");
            pilih = bacaPilihan("Pilih: ", 0, 6);
            if (pilih == 1) {
                Produk p = hash.get(bacaInt("Kode: "));
                if (p == null) System.out.println("Produk tidak ditemukan.");
                else System.out.println(p);
            } else if (pilih == 3) {
                keranjang.tampil();
            } else if (pilih == 2) {
                tambahKeKeranjang();
            } else if (pilih == 4) {
                int kode = bacaInt("Kode produk yang dihapus: ");
                if (keranjang.hapusItem(kode)) System.out.println("Item dihapus dari keranjang.");
                else System.out.println("Item tidak ditemukan di keranjang.");
            } else if (pilih == 5) {
                checkout();
            } else if (pilih == 6) {
                riwayat.tampilMaju();
            }
        }
    }

    static void tambahKeKeranjang() {
        int kode = bacaInt("Kode produk: ");
        Produk produk = hash.get(kode);
        if (produk == null) {
            System.out.println("Produk tidak ditemukan.");
            return;
        }
        int qty = bacaPilihan("Jumlah (bilangan positif): ", 1, Integer.MAX_VALUE);
        if (qty > produk.getStok()) {
            System.out.println("Stok tidak mencukupi.");
            return;
        }
        keranjang.tambahItem(produk, qty);
        System.out.println("Produk ditambahkan ke keranjang.");
    }

    static void checkout() {
        if (keranjang.isEmpty()) {
            System.out.println("Keranjang kosong.");
            return;
        }

        double totalBelanja = keranjang.hitungTotal();
        boolean diantar = bacaPilihan("Antar ke rumah? (1=Ya, 0=Tidak): ", 0, 1) == 1;
        String tujuan = "";
        int jarak = 0;
        double ongkir = 0;
        if (diantar) {
            System.out.println("Pilih tujuan:");
            for (int i = 1; i < peta.getJumlahNode(); i++) {
                System.out.println(i + ". " + peta.getNama(i));
            }
            int nodeTujuan = bacaPilihan("Nomor tujuan: ", 1, peta.getJumlahNode() - 1);
            tujuan = peta.getNama(nodeTujuan);
            jarak = peta.jarakTerpendek(nodeTujuan);
            if (jarak < 0) {
                System.out.println("Tujuan tidak terhubung dengan toko.");
                return;
            }
            ongkir = jarak * 7000;
        }

        String ringkasan = keranjang.checkoutDanRingkas();
        if (ringkasan == null || ringkasan.trim().isEmpty()) {
            System.out.println("Checkout gagal. Periksa stok produk.");
            return;
        }
        Transaksi transaksi = new Transaksi(
            idTransaksi++, totalBelanja, ringkasan, diantar, tujuan, jarak, ongkir
        );
        riwayat.tambahRiwayat(transaksi);
        System.out.println("Checkout berhasil.");
        System.out.println(transaksi);
    }

    static void menuPengantaran() {
        int pilih;
        do {
            System.out.println("\n--- PETA PENGANTARAN ---");
            System.out.println("1. Tampilkan adjacency matrix");
            System.out.println("2. BFS");
            System.out.println("3. DFS");
            System.out.println("4. Prim (jarak minimum)");
            System.out.println("5. Kruskal (jarak minimum)");
            System.out.println("6. Kelola lokasi dan jalan");
            System.out.println("0. Kembali");

            pilih = bacaPilihan("Pilih: ", 0, 6);
            if (pilih == 1) {
                peta.tampilMatrix();
            } else if (pilih == 2 || pilih == 3) {
                peta.tampilLokasi();
                int awal = bacaPilihan(
                    "Node awal: ",
                    0,
                    peta.getJumlahNode() - 1
                );
                if (pilih == 2) {
                    peta.bfs(awal);
                } else {
                    peta.dfs(awal);
                }
            } else if (pilih == 4) {
                peta.prim();
            } else if (pilih == 5) {
                peta.kruskal();
            } else if (pilih == 6) {

                int kelola;
                do {
                    System.out.println("\n--- KELOLA LOKASI DAN JALAN ---");
                    System.out.println("1. Tambah lokasi");
                    System.out.println("2. Hapus lokasi");
                    System.out.println("3. Tambah jalan");
                    System.out.println("4. Hapus jalan");
                    System.out.println("5. Tampilkan daftar lokasi (adjency matrix)");
                    System.out.println("0. Kembali");
                    
                    kelola = bacaPilihan("Pilih: ", 0, 5);
                    if (kelola == 1) {
                        System.out.println();
                        System.out.print("Masukkan nama lokasi: ");
                        String nama = scanner.nextLine();
                        peta.tambahLokasi(nama);
                    } else if (kelola == 2) {
                        System.out.println();
                        peta.tampilLokasi();
                        int index = bacaPilihan(
                            "Pilih nomor lokasi yang ingin dihapus: ",
                            0,
                            peta.getJumlahNode() - 1
                        );
                        peta.hapusLokasi(index);
                    } else if (kelola == 3) {
                        System.out.println();
                        peta.tampilLokasi();
                        int asal = bacaPilihan(
                            "Pilih lokasi asal: ",
                            0,
                            peta.getJumlahNode() - 1
                        );
                        int tujuan = bacaPilihan(
                            "Pilih lokasi tujuan: ",
                            0,
                            peta.getJumlahNode() - 1
                        );
                        int jarak = bacaPilihan(
                            "Masukkan jarak (km): ",
                            1,
                            100000
                        );
                        peta.tambahJalan(asal, tujuan, jarak);
                    } else if (kelola == 4) {
                        System.out.println();
                        peta.tampilLokasi();
                        int asal = bacaPilihan(
                            "Pilih lokasi asal: ",
                            0,
                            peta.getJumlahNode() - 1
                        );
                        int tujuan = bacaPilihan(
                            "Pilih lokasi tujuan: ",
                            0,
                            peta.getJumlahNode() - 1
                        );
                        peta.hapusJalan(asal, tujuan);
                    } else if (kelola == 5) {
                        peta.tampilMatrix();
                    }
                } while (kelola != 0);
            }
        } while (pilih != 0);
    }
}
