// 2011

import java.util.Scanner;

class LC2011 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int value = 0;

        for (int i = 0; i < n; i++) {
            String operation = sc.next();

            if (operation.equals("++X") || operation.equals("X++")) {
                value++;
            } else {
                value--;
            }
        }

        System.out.println(value);

                sc.close();

    }
}