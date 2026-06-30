package myfirstproject;
import java.util.Scanner;

public class StrongNum {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int st = sc.nextInt();
        int end = sc.nextInt();

        for (; st <= end; st++) {

            int num = st;
            int sum = 0;

            for (; num != 0; ) {     // Outer loop for digits

                int digit = num % 10;
                int fact = 1;

                for (int i = 1; i <= digit; i++) {   // Inner loop for factorial
                    fact *= i;
                }

                sum += fact;
                num /= 10;
            }

            if (sum == st) {
                System.out.println(st);
            }
        }

        sc.close();
    }
}