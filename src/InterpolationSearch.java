public class InterpolationSearch {

    public static int search(int[] data, int target) {
        int low = 0;
        int high = data.length - 1;
        int comparisons = 0;

        while (low <= high
                && target >= data[low]
                && target <= data[high]) {

            if (data[low] == data[high]) {
                comparisons++;

                System.out.println("Pos: " + low
                        + " | Harga: " + data[low]);

                if (data[low] == target) {
                    System.out.println("Total perbandingan: " + comparisons);
                    return low;
                }
                break;
            }

            int pos = low + (int) (
                    ((double) (target - data[low]) * (high - low))
                            / (data[high] - data[low])
            );

            comparisons++;

            System.out.println("Low: " + low
                    + " | High: " + high
                    + " | Pos: " + pos
                    + " | Harga: " + data[pos]);

            if (data[pos] == target) {
                System.out.println("Total perbandingan: " + comparisons);
                return pos;
            }

            if (data[pos] < target) {
                low = pos + 1;
            } else {
                high = pos - 1;
            }
        }

        System.out.println("Total perbandingan: " + comparisons);
        return -1;
    }
}
