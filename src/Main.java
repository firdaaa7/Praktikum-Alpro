
import java.util.Scanner;

public class Main {

    static String[] usernames = {
            "adi", "agus", "andi", "arif", "budi",
            "dimas", "doni", "eka", "farhan", "fikri",
            "galih", "hadi", "ilham", "indah", "joko",
            "lina", "maya", "nanda", "putri", "rizky"
    };

    static int[] prices = new int[50];

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int[] data = new int[100];

        for (int i = 0; i < data.length; i++) {
            data[i] = ((i * 7919 + 23571) % 1000000) + 1000;
        }

        for (int i = 0; i < prices.length; i++) {
            prices[i] = (i + 1) * 10000;
        }

        System.out.println("=================================");
        System.out.println("          Z-APP SYSTEM");
        System.out.println("=================================");
        System.out.println("1. Sorting System");
        System.out.println("2. Cari Nama Pengguna (Binary Search)");
        System.out.println("3. Pencarian Harga Toko");
        System.out.println("4. Cari Nama Pengguna (Fibonacci Search)");
        System.out.println("5. Pembayaran dan Hitung Kembalian");
        System.out.print("Pilihan: ");

        int menu = input.nextInt();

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

            default:
                System.out.println("Pilihan tidak valid.");
        }

        input.close();
    }

    public static void sortingMenu(Scanner input, int[] data) {
        System.out.println("\nPilih Algoritma Sorting:");
        System.out.println("1. Bubble Sort");
        System.out.println("2. Selection Sort");
        System.out.println("3. Insertion Sort");
        System.out.println("4. Shell Sort");
        System.out.println("5. Merge Sort");
        System.out.println("6. Quick Sort");
        System.out.print("Pilihan: ");

        int algoritma = input.nextInt();

        if (algoritma < 1 || algoritma > 6) {
            System.out.println("Pilihan algoritma tidak valid.");
            return;
        }

        System.out.println("\nPilih Urutan:");
        System.out.println("1. Ascending");
        System.out.println("2. Descending");
        System.out.print("Pilihan: ");

        int urutan = input.nextInt();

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
        String target = input.next();

        System.out.println("\nProses Binary Search:");

        int result = BinarySearch.searchUsername(usernames, target);

        if (result != -1) {
            System.out.println("Username ditemukan pada indeks: " + result);
        } else {
            System.out.println("Username tidak ditemukan.");
        }
    }

    public static void priceMenu(Scanner input) {
        System.out.println("\n=== DATA HARGA TOKO ===");

        for (int price : prices) {
            System.out.print(price + " ");
        }

        System.out.print("\nMasukkan harga yang dicari: ");
        int target = input.nextInt();

        System.out.println("\nPilih Algoritma Pencarian:");
        System.out.println("1. Binary Search");
        System.out.println("2. Interpolation Search");
        System.out.print("Pilihan: ");

        int pilihan = input.nextInt();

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
        String target = input.next();

        int result = FibonacciSearch.search(usernames, target);

        if (result != -1) {
            System.out.println("\nUsername ditemukan!");
            System.out.println("Username: " + usernames[result]);
            System.out.println("Indeks: " + result);
        } else {
            System.out.println("\nUsername tidak ditemukan.");
        }
    }

    public static void paymentMenu(Scanner input) {
        System.out.println("\n=== DAFTAR HARGA PRODUK ===");

        for (int i = 0; i < prices.length; i++) {
            System.out.println((i + 1) + ". Rp" + prices[i]);
        }

        System.out.print("\nPilih nomor produk: ");
        int pilihan = input.nextInt();

        if (pilihan < 1 || pilihan > prices.length) {
            System.out.println("Pilihan produk tidak valid.");
            return;
        }

        int price = prices[pilihan - 1];

        System.out.println("\nHarga produk: Rp" + price);

        System.out.print("Masukkan uang yang diterima: Rp");
        int payment = input.nextInt();

        if (payment < 0) {
            System.out.println("Jumlah pembayaran tidak valid.");
            return;
        }

        GreedyCoinChange.calculateChange(price, payment);
    }
}
