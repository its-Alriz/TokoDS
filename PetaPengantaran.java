// Dikerjakan: Anggota 6 -> MATERI GRAF (adjacency matrix, 6 node hardcode)
// Node 0 = Toko, 1..5 = rumah pelanggan. Bobot = jarak (km). 0 = tidak ada jalan.

public class PetaPengantaran {

    private int n = 6;
    private int[][] matrix = new int[6][6];
    private String[] nama = {
        "Toko", "Budi", "Siti", "Andi", "Dewi", "Rudi"
    };

    // Constructor
    public PetaPengantaran() {
        tambahJalan(0, 1, 4);
        tambahJalan(0, 2, 2);
        tambahJalan(1, 2, 1);
        tambahJalan(1, 3, 5);
        tambahJalan(2, 3, 8);
        tambahJalan(2, 4, 10);
        tambahJalan(3, 4, 2);
        tambahJalan(3, 5, 6);
        tambahJalan(4, 5, 3);
    }

    // Menambahkan jalan
    private void tambahJalan(int a, int b, int jarak) {
        matrix[a][b] = jarak;
        matrix[b][a] = jarak;
    }
    public String getNama(int i) {
        return nama[i];
    }
    public int getJumlahNode() {
        return n;
    }

    // Dijkstra: mencari jarak terpendek dari Toko (node 0)
    public int jarakTerpendek(int tujuan) {
        int[] jarak = new int[n];
        boolean[] dikunjungi = new boolean[n];

        for (int i = 0; i < n; i++) {
            jarak[i] = Integer.MAX_VALUE;
        }
        jarak[0] = 0;

        for (int langkah = 0; langkah < n - 1; langkah++) {
            int sekarang = -1;
            int jarakMinimum = Integer.MAX_VALUE;

            for (int i = 0; i < n; i++) {
                if (!dikunjungi[i] && jarak[i] < jarakMinimum) {
                    jarakMinimum = jarak[i];
                    sekarang = i;
                }
            }

            if (sekarang == -1) {
                break;
            }
            dikunjungi[sekarang] = true;

            for (int i = 0; i < n; i++) {
                if (!dikunjungi[i] && matrix[sekarang][i] != 0
                        && jarak[sekarang] != Integer.MAX_VALUE) {
                    int jarakBaru = jarak[sekarang] + matrix[sekarang][i];
                    if (jarakBaru < jarak[i]) {
                        jarak[i] = jarakBaru;
                    }
                }
            }
        }

        return jarak[tujuan] == Integer.MAX_VALUE ? -1 : jarak[tujuan];
    }

    // 1. MENAMPILKAN ADJACENCY MATRIX
    public void tampilMatrix() {

        System.out.println("\n=== ADJACENCY MATRIX ===");
        System.out.print("        ");

        for (int j = 0; j < n; j++) {
            System.out.printf("%-8s", nama[j]);
        }
        System.out.println();

        for (int i = 0; i < n; i++) {
            System.out.printf("%-8s", nama[i]);

            for (int j = 0; j < n; j++) {
                System.out.printf("%-8d", matrix[i][j]);
            }
            System.out.println();
        }
        System.out.println("\nKeterangan: 0 = Tidak ada jalan");
    }

    // 2. BREADTH FIRST SEARCH (BFS)
    public void bfs(int awal) {

        boolean[] visited = new boolean[n];

        // Queue menggunakan array sederhana
        int[] queue = new int[n];
        int depan = 0;
        int belakang = 0;

        // Memasukkan node awal
        queue[belakang++] = awal;
        visited[awal] = true;
        System.out.println("\n=== HASIL BFS ===");

        while (depan < belakang) {
            int sekarang = queue[depan++];
            System.out.print(nama[sekarang] + " ");

            // Memeriksa seluruh tetangga
            for (int i = 0; i < n; i++) {
                if (matrix[sekarang][i] != 0 && !visited[i]) {
                    visited[i] = true;
                    queue[belakang++] = i;
                }
            }
        }
        System.out.println();
    }

    // 3. DEPTH FIRST SEARCH (DFS)
    public void dfs(int awal) {
        boolean[] visited = new boolean[n];
        System.out.println("\n=== HASIL DFS ===");

        dfsRekursif(awal, visited);
        System.out.println();
    }
    private void dfsRekursif(int sekarang, boolean[] visited) {

        // Tandai node sudah dikunjungi
        visited[sekarang] = true;
        System.out.print(nama[sekarang] + " ");

        // Memeriksa tetangga
        for (int i = 0; i < n; i++) {
            if (matrix[sekarang][i] != 0 && !visited[i]) {
                dfsRekursif(i, visited);
            }
        }
    }

    // 4. PRIM ALGORITHM
    public void prim() {
        boolean[] masuk = new boolean[n];
        int totalJarak = 0;
        int jumlahSisi = 0;
        masuk[0] = true;

        System.out.println("\n=== MINIMUM SPANNING TREE (PRIM) ===");

        while (jumlahSisi < n - 1) {
            int min = Integer.MAX_VALUE;
            int asal = -1;
            int tujuan = -1;

            // Mencari sisi dengan bobot terkecil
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

            // Jika tidak ditemukan jalan
            if (tujuan == -1) {
                System.out.println("Graf tidak terhubung!");
                return;
            }

            // Menambahkan node ke MST
            masuk[tujuan] = true;
            jumlahSisi++;
            totalJarak += min;

            System.out.println(
                nama[asal] + " - " + nama[tujuan]
                + " : " + min + " km"
            );
        }
        System.out.println("----------------------------");
        System.out.println("Total jarak minimum: " + totalJarak + " km");
    }

    // 5. KRUSKAL ALGORITHM
    // Class untuk menyimpan sisi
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

    // Union-Find: mencari parent
    private int cari(int[] parent, int x) {
        if (parent[x] != x) {
            parent[x] = cari(parent, parent[x]);
        }
        return parent[x];
    }

    // Union-Find: menggabungkan dua kelompok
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

        // Menyimpan seluruh sisi
        Edge[] edges = new Edge[n * (n - 1) / 2];
        int jumlahEdge = 0;

        // Mengambil sisi dari adjacency matrix
        for (int i = 0; i < n; i++) {
            for (int j = i + 1; j < n; j++) {
                if (matrix[i][j] != 0) {
                    edges[jumlahEdge++] =
                        new Edge(i, j, matrix[i][j]);
                }
            }
        }

        // Mengurutkan sisi berdasarkan bobot (Bubble Sort)
        for (int i = 0; i < jumlahEdge - 1; i++) {
            for (int j = 0; j < jumlahEdge - i - 1; j++) {
                if (edges[j].bobot > edges[j + 1].bobot) {
                    Edge temp = edges[j];
                    edges[j] = edges[j + 1];
                    edges[j + 1] = temp;
                }
            }
        }

        // Inisialisasi Union-Find
        int[] parent = new int[n];
        for (int i = 0; i < n; i++) {
            parent[i] = i;
        }

        int totalJarak = 0;
        int jumlahSisi = 0;
        System.out.println("\n=== MINIMUM SPANNING TREE (KRUSKAL) ===");

        // Memilih sisi berdasarkan bobot terkecil
        for (int i = 0; i < jumlahEdge; i++) {
            Edge e = edges[i];

            // Memeriksa apakah sisi membentuk siklus
            if (gabung(parent, e.asal, e.tujuan)) {
                System.out.println(
                    nama[e.asal] + " - " + nama[e.tujuan]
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
