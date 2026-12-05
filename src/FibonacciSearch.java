
public class FibonacciSearch {

    public static int search(String[] arr, String target) {
        int n = arr.length;

        int fibMMm2 = 0;
        int fibMMm1 = 1;
        int fibM = fibMMm2 + fibMMm1;

        while (fibM < n) {
            fibMMm2 = fibMMm1;
            fibMMm1 = fibM;
            fibM = fibMMm2 + fibMMm1;
        }

        int offset = -1;
        int comparisons = 0;

        System.out.println("\nProses Fibonacci Search:");

        while (fibM > 1) {
            int i = Math.min(offset + fibMMm2, n - 1);

            comparisons++;

            System.out.println("\nPerbandingan ke-" + comparisons);
            System.out.println("fibM    : " + fibM);
            System.out.println("fibMMm1 : " + fibMMm1);
            System.out.println("fibMMm2 : " + fibMMm2);
            System.out.println("offset  : " + offset);
            System.out.println("Index   : " + i);
            System.out.println("Data    : " + arr[i]);

            int result = arr[i].compareToIgnoreCase(target);

            if (result < 0) {
                fibM = fibMMm1;
                fibMMm1 = fibMMm2;
                fibMMm2 = fibM - fibMMm1;
                offset = i;

            } else if (result > 0) {
                fibM = fibMMm2;
                fibMMm1 = fibMMm1 - fibMMm2;
                fibMMm2 = fibM - fibMMm1;

            } else {
                System.out.println("\nTotal perbandingan: " + comparisons);
                return i;
            }
        }

        if (fibMMm1 != 0 && offset + 1 < n) {
            comparisons++;

            System.out.println("\nPerbandingan ke-" + comparisons);
            System.out.println("Index   : " + (offset + 1));
            System.out.println("Data    : " + arr[offset + 1]);

            if (arr[offset + 1].equalsIgnoreCase(target)) {
                System.out.println("\nTotal perbandingan: " + comparisons);
                return offset + 1;
            }
        }

        System.out.println("\nTotal perbandingan: " + comparisons);
        return -1;
    }
}
