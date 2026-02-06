package Seriess;

import java.util.Scanner;

public class Pattern2 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms N: ");
        int N = sc.nextInt();

        int oddValue = 1;

        for (int i = 1; i <= N; i++) {
            int term;

            if (i % 2 == 1) { 
                term = oddValue;
                oddValue += 3;
            } else { 
                term = 2 * i;
            }

           
            if (i % 2 == 0)
                term = -term;

            System.out.print(term + " ");
        }

        sc.close();
    }
}
