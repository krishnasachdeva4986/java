// 1920
import java.util.Scanner;

class LC1920 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        int[] ans = new int[n];

        for (int i = 0; i < n; i++) {
            ans[i] = nums[nums[i]];
        }

        for (int i = 0; i < n; i++) {
            System.out.print(ans[i] + " ");

                    sc.close();

        }
    }
}