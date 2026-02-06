package Seriess;

import java.util.Scanner;

public class Pattern1 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of terms (N): ");
        int N = sc.nextInt();

        int a = 1, b = 1;

        if (N >= 1)
            System.out.print(a + " ");
        if (N >= 2)
            System.out.print(b + " ");

        for (int i = 3; i <= N; i++) {
            int c = a + b;
            System.out.print(c + " ");
            a = b;
            b = c;
        }

        sc.close();
    }
}

