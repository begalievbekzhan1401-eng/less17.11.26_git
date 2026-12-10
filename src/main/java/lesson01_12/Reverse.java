package lesson01_12;

import java.util.Scanner;

public class Reverse {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("print numbers for 4x array:");
        int[] array1 = new int[4];
        for (int i = 0; i < array1.length; i++) {
            array1[i] = sc.nextInt();
        }
        System.out.println("your array:");
        for (int i = 0; i < array1.length; i++) {
            System.out.print(array1[i] + " ");
        }
        System.out.println();
        System.out.println("your reverse array:");
        int[] array_inverse1 = new int[4];
        for (int i = 0; i < array1.length; i++) {
            array_inverse1[i] = array1[array1.length - i-1];
        }
        for (int i = 0; i < array_inverse1.length; i++) {
            System.out.print(array_inverse1[i] + " ");
        }
        System.out.println();
    }
}
