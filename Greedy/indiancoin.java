package Greedy;

// public class indiancoin {
//         int coins[] = {1, 2, 5, 10, 20, 50, 100, 200, 500, 2000};
//         int amount = 1000;
//         java.util.Arrays.sort(coins);
//         int count = 0;
//         for (int i = coins.length - 1; i >= 0; i--) {
//             while (amount >= coins[i]) {
//                 amount -= coins[i];
//                 count++;
//             }
//         }
//         System.out.println("Minimum number of coins: " + count);
//     }
// }

class indiancoin{
    public static void main(String[] args) {
        Integer coins[] = {1, 2, 5, 10, 20, 50, 100, 200, 500, 2000};
        java.util.Arrays.sort(coins , java.util.Comparator.reverseOrder());
        int amount = 1000;
        int count = 0;
        for (int i = 0; i < coins.length; i++) {
            while (amount >= coins[i]) {
                amount -= coins[i];
                count++;
            }
        }
        System.out.println("Minimum number of coins: " + count);
    }
}