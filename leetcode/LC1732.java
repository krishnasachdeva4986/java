// 1732

import java.util.Scanner;

class LC1732 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int n = sc.nextInt();
        int[] gain = new int[n];

        for (int i = 0; i < n; i++) {
            gain[i] = sc.nextInt();
        }

        int altitude = 0;
        int maxAltitude = 0;

        for (int value : gain) {
            altitude += value;

            if (altitude > maxAltitude) {
                maxAltitude = altitude;
            }
        }

        System.out.println(maxAltitude);

                sc.close();

    }
}