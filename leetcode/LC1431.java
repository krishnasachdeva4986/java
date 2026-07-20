// 1431

import java.util.Scanner;

class LC1431 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] candies = new int[n];

        for (int i = 0; i < n; i++) {
            candies[i] = sc.nextInt();
        }

        int extraCandies = sc.nextInt();
        int max = 0;

        for (int candy : candies) {
            if (candy > max) {
                max = candy;
            }
        }

        for (int candy : candies) {
            System.out.print((candy + extraCandies >= max) + " ");
        }

                sc.close();

    }
}