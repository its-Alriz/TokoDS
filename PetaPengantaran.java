// Dikerjakan: Anggota 6 -> MATERI GRAF (adjacency matrix, 6 node hardcode)
// Node 0 = Toko, 1..5 = rumah pelanggan. Bobot = jarak (km). 0 = tidak ada jalan.
import java.util.ArrayList;
public class PetaPengantaran {

    private ArrayList<String> nama = new ArrayList<>();
    private int[][] matrix = new int[0][0];

    public PetaPengantaran() {
        nama.add("Toko");
        nama.add("Budi");
        nama.add("Siti");
        nama.add("Andi");
        nama.add("Dewi");
        nama.add("Rudi");

        matrix = new int[nama.size()][nama.size()];

        isiJalanAwal(0, 1, 4);
        isiJalanAwal(0, 2, 2);
        isiJalanAwal(1, 2, 1);
        isiJalanAwal(1, 3, 5);
        isiJalanAwal(2, 3, 8);
        isiJalanAwal(2, 4, 10);
        isiJalanAwal(3, 4, 2);
        isiJalanAwal(3, 5, 6);
        isiJalanAwal(4, 5, 3);
    }
    private void isiJalanAwal(int a, int b, int jarak) {
        matrix[a][b] = jarak;
        matrix[b][a] = jarak;
    }

    // MENGELOLA LOKASI
    // Menambahkan lokasi
    public void tambahLokasi(String namaLokasi) {
        if (namaLokasi == null || namaLokasi.trim().isEmpty()) {
            System.out.println("Nama lokasi tidak boleh kosong!");
            return;
        }
        namaLokasi = namaLokasi.trim();

        for (String lokasi : nama) {
            if (lokasi.equalsIgnoreCase(namaLokasi)) {
                System.out.println("Lokasi sudah tersedia!");
                return;
            }
        }
        int n = nama.size();
        int[][] baru = new int[n + 1][n + 1];
        for (int i = 0; i < n; i++) {
            for (int j = 0; j < n; j++) {
                baru[i][j] = matrix[i][j];
            }
        }
        matrix = baru;
        nama.add(namaLokasi);
        System.out.println("Lokasi berhasil ditambahkan!");
    }

    // Menghapus lokasi
    public void hapusLokasi(int index) {
        if (!validasiNode(index)) {
            System.out.println("Nomor lokasi tidak valid!");
            return;
        }
        if (nama.size() <= 1) {
            System.out.println("Minimal harus ada 1 lokasi!");
            return;
        }
        int n = nama.size();

        int[][] baru = new int[n - 1][n - 1];
        int x = 0;
        for (int i = 0; i < n; i++) {
            if (i == index) {
                continue;
            }
            int y = 0;
            for (int j = 0; j < n; j++) {
                if (j == index) {
                    continue;
                }
                baru[x][y] = matrix[i][j];
                y++;
            }
            x++;
        }
        matrix = baru;
        nama.remove(index);
        System.out.println("Lokasi berhasil dihapus!");
        System.out.println("Jalan yang terhubung dengan lokasi tersebut juga dihapus.");
    }

    // MENGELOLA JALAN
    // Menambahkan jalan
    public void tambahJalan(int a, int b, int jarak) {
        if (!validasiNode(a) || !validasiNode(b)) {
            System.out.println("Nomor lokasi tidak valid!");
            return;
        }
        if (a == b) {
            System.out.println("Lokasi tidak boleh terhubung dengan dirinya sendiri!");
            return;
        }
        if (jarak <= 0) {
            System.out.println("Jarak harus lebih dari 0!");
            return;
        }
        if (matrix[a][b] != 0) {
            System.out.println("Jalan sudah tersedia!");
            return;
        }
        matrix[a][b] = jarak;
        matrix[b][a] = jarak;
        System.out.println("Jalan berhasil ditambahkan!");
    }

    // Menghapus jalan
    public void hapusJalan(int a, int b) {
        if (!validasiNode(a) || !validasiNode(b)) {
            System.out.println("Nomor lokasi tidak valid!");
            return;
        }
        if (a == b) {
            System.out.println("Lokasi tidak boleh sama!");
            return;
        }
        if (matrix[a][b] == 0) {
            System.out.println("Jalan tidak ditemukan!");
            return;
        }
        matrix[a][b] = 0;
        matrix[b][a] = 0;
        System.out.println("Jalan berhasil dihapus!");
    }


    private boolean validasiNode(int index) {
        return index >= 0 && index < nama.size();
    }
    public int getJumlahNode() {
        return nama.size();
    }
    public String getNama(int index) {
        return nama.get(index);
    }

    public int dijkstra(int awal, int tujuan) {
        if (!validasiNode(awal) || !validasiNode(tujuan)) {
            return -1;
        }

        int n = nama.size();
        int[] jarak = new int[n];
        boolean[] dikunjungi = new boolean[n];
        for (int i = 0; i < n; i++) {
            jarak[i] = Integer.MAX_VALUE;
        }
        jarak[awal] = 0;

        for (int langkah = 0; langkah < n; langkah++) {
            int sekarang = -1;
            int jarakMinimum = Integer.MAX_VALUE;
            for (int i = 0; i < n; i++) {
                if (!dikunjungi[i] && jarak[i] < jarakMinimum) {
                    sekarang = i;
                    jarakMinimum = jarak[i];
                }
            }

            if (sekarang == -1) {
                break;
            }
            if (sekarang == tujuan) {
                return jarak[sekarang];
            }

            dikunjungi[sekarang] = true;
            for (int tetangga = 0; tetangga < n; tetangga++) {
                int bobot = matrix[sekarang][tetangga];
                if (!dikunjungi[tetangga] && bobot > 0) {
                    long jarakBaru = (long) jarak[sekarang] + bobot;
                    if (jarakBaru < jarak[tetangga]) {
                        jarak[tetangga] = (int) jarakBaru;
                    }
                }
            }
        }

        return -1;
    }

    public void tampilLokasi() {
        System.out.println("\n=== DAFTAR LOKASI ===");
        for (int i = 0; i < nama.size(); i++) {
            System.out.println(i + ". " + nama.get(i));
        }
        System.out.println("Jumlah lokasi: " + nama.size());
    }

    // ADJACENCY MATRIX
    public void tampilMatrix() {
        int n = nama.size();
        System.out.println("\n=== ADJACENCY MATRIX ===");
        System.out.print("        ");
        for (int j = 0; j < n; j++) {
            System.out.printf("%-12s", nama.get(j));
        }
        System.out.println();
        for (int i = 0; i < n; i++) {
            System.out.printf("%-8s", nama.get(i));
            for (int j = 0; j < n; j++) {
                System.out.printf("%-12d", matrix[i][j]);
            }
            System.out.println();
        }
        System.out.println("\nKeterangan: 0 = Tidak ada jalan");
    }

    // BFS
    public void bfs(int awal) {
        if (!validasiNode(awal)) {
            System.out.println("Node awal tidak valid!");
            return;
        }
        int n = nama.size();
        boolean[] visited = new boolean[n];
        int[] queue = new int[n];
        int depan = 0;
        int belakang = 0;
        queue[belakang++] = awal;
        visited[awal] = true;
        System.out.println("\n=== HASIL BFS ===");

        while (depan < belakang) {
            int sekarang = queue[depan++];
            System.out.print(nama.get(sekarang) + " ");
            for (int i = 0; i < n; i++) {
                if (matrix[sekarang][i] != 0 && !visited[i]) {
                    visited[i] = true;
                    queue[belakang++] = i;
                }
            }
        }
        System.out.println();
    }

    // DFS
    public void dfs(int awal) {
        if (!validasiNode(awal)) {
            System.out.println("Node awal tidak valid!");
            return;
        }
        boolean[] visited = new boolean[nama.size()];
        System.out.println("\n=== HASIL DFS ===");
        dfsRekursif(awal, visited);
        System.out.println();
    }
    private void dfsRekursif(int sekarang, boolean[] visited) {
        visited[sekarang] = true;
        System.out.print(nama.get(sekarang) + " ");
        for (int i = 0; i < nama.size(); i++) {
            if (matrix[sekarang][i] != 0 && !visited[i]) {
                dfsRekursif(i, visited);
            }
        }
    }

    // PRIM
    public void prim() {
        int n = nama.size();
        if (n < 2) {
            System.out.println("Minimal harus ada 2 lokasi!");
            return;
        }
        boolean[] masuk = new boolean[n];
        int totalJarak = 0;
        int jumlahSisi = 0;
        masuk[0] = true;
        System.out.println("\n=== MINIMUM SPANNING TREE (PRIM) ===");
        
        while (jumlahSisi < n - 1) {
            int min = Integer.MAX_VALUE;
            int asal = -1;
            int tujuan = -1;
            for (int i = 0; i < n; i++) {
                if (masuk[i]) {
                    for (int j = 0; j < n; j++) {
                        if (!masuk[j] && matrix[i][j] != 0
                                && matrix[i][j] < min) {
                            min = matrix[i][j];
                            asal = i;
                            tujuan = j;
                        }
                    }
                }
            }
            if (tujuan == -1) {
                System.out.println("Graf tidak terhubung!");
                return;
            }
            masuk[tujuan] = true;
            jumlahSisi++;
            totalJarak += min;
            System.out.println(
                nama.get(asal) + " - " + nama.get(tujuan)
                + " : " + min + " km"
            );
        }
        System.out.println("----------------------------");
        System.out.println("Total jarak minimum: " + totalJarak + " km");
    }

    // KRUSKAL
    class Edge {
        int asal;
        int tujuan;
        int bobot;
        Edge(int asal, int tujuan, int bobot) {
            this.asal = asal;
            this.tujuan = tujuan;
            this.bobot = bobot;
        }
    }

    private int cari(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = cari(parent, parent[x]);
        }
        return parent[x];
    }

    private boolean gabung(int[] parent, int a, int b) {
        int rootA = cari(parent, a);
        int rootB = cari(parent, b);
        if (rootA == rootB) {
            return false;
        }
        parent[rootB] = rootA;
        return true;
    }

    public void kruskal() {
        int n = nama.size();
        if (n < 2) {
            System.out.println("Minimal harus ada 2 lokasi!");
            return;
        }
        ArrayList<Edge> edges = new ArrayList<>();

        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (matrix[i][j] != 0) {
                    edges.add(new Edge(i, j, matrix[i][j]));
                }
            }
        }

        for (int i = 0; i < edges.size() - 1; i++) {
            for (int j = 0; j < edges.size() - i - 1; j++) {
                if (edges.get(j).bobot > edges.get(j + 1).bobot) {
                    Edge temp = edges.get(j);
                    edges.set(j, edges.get(j + 1));
                    edges.set(j + 1, temp);
                }
            }
        }

        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }
        int totalJarak = 0;
        int jumlahSisi = 0;
        System.out.println("\n=== MINIMUM SPANNING TREE (KRUSKAL) ===");

        for (Edge e : edges) {
            if (gabung(parent, e.asal, e.tujuan)) {
                System.out.println(
                    nama.get(e.asal) + " - " + nama.get(e.tujuan)
                    + " : " + e.bobot + " km"
                );
                totalJarak += e.bobot;
                jumlahSisi++;
                if (jumlahSisi == n - 1) {
                    break;
                }
            }
        }
        if (jumlahSisi != n - 1) {
            System.out.println("Graf tidak terhubung!");
            return;
        }
        System.out.println("----------------------------");
        System.out.println("Total jarak minimum: " + totalJarak + " km");
    }

}
