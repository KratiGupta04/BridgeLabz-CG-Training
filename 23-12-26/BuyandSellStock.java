
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = 6;
        int arr[] = new int[n];
        System.out.println("Enter stock prices:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        int left = 0;
        int right = 1;
        int maxProfit = 0;
        int buyPrice = 0;
        int sellPrice = 0;
        while (right < n) {
            if (arr[left] < arr[right]) {
                int profit = arr[right] - arr[left];
                if (profit > maxProfit) {
                    maxProfit = profit;
                    buyPrice = arr[left];
                    sellPrice = arr[right];
                }
            } else {
                left = right;
            }
            right++;
        }
        System.out.println("Best Trade Profit: Rs " + maxProfit);
        if (maxProfit > 0) {
            System.out.println("Buy Rs " + buyPrice);
            System.out.println("Sell Rs " + sellPrice);
        } else {
            System.out.println("No profitable trade possible.");
        }
    }
}
