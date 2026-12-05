
public class GreedyCoinChange {

    public static void calculateChange(int price, int payment) {

        if (payment < price) {
            System.out.println("\nPembayaran tidak mencukupi!");
            System.out.println("Kekurangan: Rp" + (price - payment));
            return;
        }

        int change = payment - price;
        int remaining = change;
        int totalCoins = 0;

        int[] denominations = {
                100000, 50000, 20000, 10000,
                5000, 2000, 1000, 500, 200, 100
        };

        System.out.println("\n=== KALKULATOR KEMBALIAN ===");
        System.out.println("Harga pembelian : Rp" + price);
        System.out.println("Uang diterima   : Rp" + payment);
        System.out.println("Jumlah kembalian: Rp" + change);

        System.out.println("\nProses Greedy Algorithm:");

        for (int denomination : denominations) {

            while (remaining >= denomination) {

                remaining -= denomination;
                totalCoins++;

                System.out.println(
                        "Denominasi dipilih: Rp" + denomination
                );

                System.out.println(
                        "Sisa kembalian    : Rp" + remaining
                );

                System.out.println("--------------------------");
            }
        }

        System.out.println("\n=== HASIL AKHIR ===");

        if (remaining == 0) {
            System.out.println("Total denominasi digunakan: " + totalCoins);
            System.out.println("Kembalian berhasil dihitung.");
        } else {
            System.out.println("Total denominasi digunakan: " + totalCoins);
            System.out.println("Sisa yang belum dapat dibayarkan: Rp" + remaining);
            System.out.println("Jumlah kembalian tidak dapat direpresentasikan "
                    + "dengan denominasi yang tersedia.");
        }
    }
}
