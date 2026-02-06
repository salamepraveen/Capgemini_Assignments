package Seriess;

import java.util.Scanner;

public class Series {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms (N): ");
        int N = sc.nextInt();

        int term = 1;
        System.out.print(term + " ");

        for (int i = 1; i < N; i++) {
            term = term + (i * i);   // add square number

            if (i % 2 == 1) {
                System.out.print(-term + " ");
            } else {
                System.out.print(term + " ");
            }
        }

        sc.close();
    }
}
