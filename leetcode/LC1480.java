// 1480
import java.util.Scanner;

class LC1480 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] nums = new int[n];

        for (int i = 0; i < n; i++) {
            nums[i] = sc.nextInt();
        }

        for (int i = 1; i < n; i++) {
            nums[i] = nums[i] + nums[i - 1];
        }

        for (int i = 0; i < n; i++) {
            System.out.print(nums[i] + " ");

                    sc.close();

        }
    }
}