package Seriess;

import java.util.Scanner;

public class Pattern3 {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter number of terms (N): ");
        int N = sc.nextInt();

        int[] arr = new int[N];
        arr[0] = 1;

        int diff = 4;
        int inc = -1;

        for (int i = 1; i < N; i++) {
            arr[i] = arr[i - 1] + diff;
            diff = diff + inc;
            inc = inc + 2;
        }

        for (int i = 0; i < N; i++) {
            System.out.print(arr[i] + " ");
        }

        sc.close();
    }
}

