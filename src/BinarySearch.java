public class BinarySearch {

    public static int searchUsername(String[] data, String target) {
        int low = 0;
        int high = data.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;

            System.out.println("Low: " + low
                    + " | High: " + high
                    + " | Mid: " + mid
                    + " | Data: " + data[mid]);

            int result = data[mid].compareToIgnoreCase(target);

            if (result == 0) {
                System.out.println("Total perbandingan: " + comparisons);
                return mid;
            } else if (result < 0) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Total perbandingan: " + comparisons);
        return -1;
    }

    public static int searchPrice(int[] data, int target) {
        int low = 0;
        int high = data.length - 1;
        int comparisons = 0;

        while (low <= high) {
            int mid = low + (high - low) / 2;
            comparisons++;

            System.out.println("Low: " + low
                    + " | High: " + high
                    + " | Mid: " + mid
                    + " | Harga: " + data[mid]);

            if (data[mid] == target) {
                System.out.println("Total perbandingan: " + comparisons);
                return mid;
            } else if (data[mid] < target) {
                low = mid + 1;
            } else {
                high = mid - 1;
            }
        }

        System.out.println("Total perbandingan: " + comparisons);
        return -1;
    }
}
