
import java.util.Scanner;

public class Main {

    static String[] usernames = {
            "adi", "agus", "andi", "arif", "budi",
            "dimas", "doni", "eka", "farhan", "fikri",
            "galih", "hadi", "ilham", "indah", "joko",
            "lina", "maya", "nanda", "putri", "rizky"
    };

    static int[] prices = new int[50];

    static BST searchHistory = new BST();
    static HuffmanCoding huffman = new HuffmanCoding();

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        int[] data = new int[100];

        for (int i = 0; i < data.length; i++) {
            data[i] = ((i * 7919 + 23571) % 1000000) + 1000;
        }

        for (int i = 0; i < prices.length; i++) {
            prices[i] = (i + 1) * 10000;
        }

        boolean running = true;

        while (running) {

            System.out.println("\n=================================");
            System.out.println("          Z-APP SYSTEM");
            System.out.println("=================================");
            System.out.println("1. Sorting System");
            System.out.println("2. Cari Nama Pengguna (Binary Search)");
            System.out.println("3. Pencarian Harga Toko");
            System.out.println("4. Cari Nama Pengguna (Fibonacci Search)");
            System.out.println("5. Pembayaran dan Hitung Kembalian");
            System.out.println("6. Riwayat Pencarian (BST)");
            System.out.println("7. Kompresi Obrolan (Huffman Coding)");
            System.out.println("0. Keluar");
            System.out.println("=================================");

            int menu = readInt(input, "Pilihan: ");

            switch (menu) {
                case 1:
                    sortingMenu(input, data);
                    break;

                case 2:
                    usernameMenu(input);
                    break;

                case 3:
                    priceMenu(input);
                    break;

                case 4:
                    fibonacciMenu(input);
                    break;

                case 5:
                    paymentMenu(input);
                    break;

                case 6:
                    searchHistoryMenu(input);
                    break;

                case 7:
                    chatCompressionMenu(input);
                    break;

                case 0:
                    running = false;
                    System.out.println("Terima kasih telah menggunakan Z-App!");
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }

        input.close();
    }

    public static int readInt(Scanner input, String message) {
        while (true) {
            System.out.print(message);
            String value = input.nextLine();

            try {
                return Integer.parseInt(value.trim());
            } catch (NumberFormatException e) {
                System.out.println("Masukkan angka yang valid!");
            }
        }
    }

    public static void sortingMenu(Scanner input, int[] data) {

        System.out.println("\nPilih Algoritma Sorting:");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("3. Insertion Sort");
        System.out.println("4. Shell Sort");
        System.out.println("5. Merge Sort");
        System.out.println("6. Quick Sort");

        int algoritma = readInt(input, "Pilihan: ");

        if (algoritma < 1 || algoritma > 6) {
            System.out.println("Pilihan algoritma tidak valid.");
            return;
        }

        System.out.println("\nPilih Urutan:");
        System.out.println("1. Ascending");
        System.out.println("2. Descending");

        int urutan = readInt(input, "Pilihan: ");

        if (urutan != 1 && urutan != 2) {
            System.out.println("Pilihan urutan tidak valid.");
            return;
        }

        int[] hasil = data.clone();

        System.out.println("\nArray awal:");
        InsertionSort.printArray(hasil);

        System.out.println("\nProses sorting:");

        switch (algoritma) {
            case 1:
                if (urutan == 1) {
                    BubbleSort.ascending(hasil);
                } else {
                    BubbleSort.descending(hasil);
                }
                break;

            case 2:
                if (urutan == 1) {
                    SelectionSort.ascending(hasil);
                } else {
                    SelectionSort.descending(hasil);
                }
                break;

            case 3:
                if (urutan == 1) {
                    InsertionSort.ascending(hasil);
                } else {
                    InsertionSort.descending(hasil);
                }
                break;

            case 4:
                if (urutan == 1) {
                    ShellSort.ascending(hasil);
                } else {
                    ShellSort.descending(hasil);
                }
                break;

            case 5:
                if (urutan == 1) {
                    MergeSort.ascending(hasil);
                } else {
                    MergeSort.descending(hasil);
                }
                break;

            case 6:
                if (urutan == 1) {
                    QuickSort.ascending(hasil);
                } else {
                    QuickSort.descending(hasil);
                }
                break;
        }

        System.out.println("\nHasil akhir:");
        InsertionSort.printArray(hasil);
    }

    public static void usernameMenu(Scanner input) {

        System.out.println("\n=== DATA NAMA PENGGUNA ===");

        for (String username : usernames) {
            System.out.print(username + " ");
        }

        System.out.print("\nMasukkan username yang dicari: ");
        String target = input.nextLine().trim();

        if (target.isEmpty()) {
            System.out.println("Username tidak boleh kosong.");
            return;
        }

        System.out.println("\nProses Binary Search:");

        int result = BinarySearch.searchUsername(usernames, target);

        if (result != -1) {
            System.out.println("Username ditemukan pada indeks: " + result);
            System.out.println("\nMenyimpan ke riwayat pencarian BST:");
            searchHistory.insert(usernames[result]);
        } else {
            System.out.println("Username tidak ditemukan.");
        }
    }

    public static void priceMenu(Scanner input) {

        System.out.println("\n=== DATA HARGA TOKO ===");

        for (int price : prices) {
            System.out.print(price + " ");
        }

        int target = readInt(input, "\nMasukkan harga yang dicari: ");

        System.out.println("\nPilih Algoritma Pencarian:");
        System.out.println("1. Binary Search");
        System.out.println("2. Interpolation Search");

        int pilihan = readInt(input, "Pilihan: ");

        int result;

        if (pilihan == 1) {
            System.out.println("\nProses Binary Search:");
            result = BinarySearch.searchPrice(prices, target);
        } else if (pilihan == 2) {
            System.out.println("\nProses Interpolation Search:");
            result = InterpolationSearch.search(prices, target);
        } else {
            System.out.println("Pilihan tidak valid.");
            return;
        }

        if (result != -1) {
            System.out.println("Harga ditemukan pada indeks: " + result);
            System.out.println("Harga produk: " + prices[result]);
        } else {
            System.out.println("Harga tidak ditemukan.");
        }
    }

    public static void fibonacciMenu(Scanner input) {

        System.out.println("\n=== DATA NAMA PENGGUNA ===");

        for (String username : usernames) {
            System.out.print(username + " ");
        }

        System.out.print("\nMasukkan username yang dicari: ");
        String target = input.nextLine().trim();

        if (target.isEmpty()) {
            System.out.println("Username tidak boleh kosong.");
            return;
        }

        int result = FibonacciSearch.search(usernames, target);

        if (result != -1) {
            System.out.println("\nUsername ditemukan!");
            System.out.println("Username: " + usernames[result]);
            System.out.println("Indeks: " + result);

            System.out.println("\nMenyimpan ke riwayat pencarian BST:");
            searchHistory.insert(usernames[result]);
        } else {
            System.out.println("\nUsername tidak ditemukan.");
        }
    }

    public static void paymentMenu(Scanner input) {

        System.out.println("\n=== DAFTAR HARGA PRODUK ===");

        for (int i = 0; i < prices.length; i++) {
            System.out.println((i + 1) + ". Rp" + prices[i]);
        }

        int pilihan = readInt(input, "\nPilih nomor produk: ");

        if (pilihan < 1 || pilihan > prices.length) {
            System.out.println("Pilihan produk tidak valid.");
            return;
        }

        int price = prices[pilihan - 1];

        System.out.println("\nHarga produk: Rp" + price);

        int payment = readInt(input, "Masukkan uang yang diterima: Rp");

        if (payment < 0) {
            System.out.println("Jumlah pembayaran tidak valid.");
            return;
        }

        GreedyCoinChange.calculateChange(price, payment);
    }

    public static void searchHistoryMenu(Scanner input) {

        boolean running = true;

        while (running) {

            System.out.println("\n=================================");
            System.out.println("       SEARCH HISTORY - BST");
            System.out.println("=================================");
            System.out.println("1. Tambah Riwayat Pencarian");
            System.out.println("2. Cari Riwayat Pencarian");
            System.out.println("3. Tampilkan Riwayat (In-Order)");
            System.out.println("4. Tampilkan Struktur BST");
            System.out.println("0. Kembali ke Menu Utama");

            int pilihan = readInt(input, "Pilihan: ");

            switch (pilihan) {
                case 1:
                    System.out.print("Masukkan username: ");
                    String username = input.nextLine().trim();
                    searchHistory.insert(username);
                    break;

                case 2:
                    System.out.print("Username yang dicari: ");
                    String target = input.nextLine().trim();
                    searchHistory.search(target);
                    break;

                case 3:
                    searchHistory.inOrder();
                    break;

                case 4:
                    searchHistory.displayTree();
                    break;

                case 0:
                    running = false;
                    break;

                default:
                    System.out.println("Pilihan tidak valid.");
            }
        }
    }

    public static void chatCompressionMenu(Scanner input) {

        System.out.println("\n=================================");
        System.out.println("       CHAT COMPRESSION");
        System.out.println("       HUFFMAN CODING");
        System.out.println("=================================");

        System.out.print("Masukkan pesan obrolan: ");

        String message = input.nextLine();

        if (message.trim().isEmpty()) {
            System.out.println("Pesan tidak boleh kosong!");
            return;
        }

        huffman.compress(message);
    }
}
