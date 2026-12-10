package lesson01_12;

import java.util.Scanner;

public class Reverse2D {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("print numbers to 2 by 3 array:");
        int[][] array2 = new int[2][3];
        for (int i = 0; i < array2.length; i++) {
            for (int j = 0; j < array2[i].length; j++) {
                array2[i][j] = sc.nextInt();
            }
        }
        System.out.println("your array:");
        for (int i = 0; i < array2.length; i++) {
            for (int j = 0; j < array2[i].length; j++) {
                System.out.print(array2[i][j]+" ");
            }
            System.out.println();
        }
        int[][] array2_inverse=new int[3][2];

        for (int i = 0; i < array2[0].length; i++) {
            for (int j = 0; j < array2.length; j++) {
                array2_inverse[i][j] = array2[j][i];
            }
            System.out.println();
        }
        System.out.println("your transposed array:");
        for (int i = 0; i <array2_inverse.length ; i++) {
            for (int j = 0; j <array2_inverse[i].length ; j++) {
                System.out.print(array2_inverse[i][j]+" ");

            }
            System.out.println();
        }
    }
}
