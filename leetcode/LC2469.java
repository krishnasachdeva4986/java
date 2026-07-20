// 2469

import java.util.Scanner;

class LC2469 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double celsius = sc.nextDouble();

        double kelvin = celsius + 273.15;
        double fahrenheit = celsius * 1.80 + 32.00;

        System.out.println(kelvin + " " + fahrenheit);

                sc.close();

    }
}