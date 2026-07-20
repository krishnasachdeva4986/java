// 2114

import java.util.Scanner;

class LC2114 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        sc.nextLine();

        int maxWords = 0;

        for (int i = 0; i < n; i++) {
            String sentence = sc.nextLine();
            int words = sentence.split(" ").length;

            if (words > maxWords) {
                maxWords = words;
            }
        }

        System.out.println(maxWords);

                sc.close();

    }
}