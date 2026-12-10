package lesson01_12;

import java.util.Scanner;

public class Sum_and_Avarage2D {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("print 2 by 3 array:");
        int[][] array2=new int[2][3];
        for (int i = 0; i < array2.length ; i++) {
            for (int j = 0; j < array2[i].length; j++) {
                array2[i][j]= sc.nextInt();
            }
        }
        System.out.println("array:");
        for (int i = 0; i < array2.length; i++) {
            for (int j = 0; j < array2[i].length; j++) {
                System.out.print(array2[i][j]+" ");
            }
            System.out.println();
        }
        int sum2=0;
        int sumOfElements=0;
        for (int i = 0; i < array2.length; i++) {
            for (int j = 0; j < array2[i].length; j++) {
                sum2=sum2+array2[i][j];
                sumOfElements++;
            }
        }
        System.out.println("Sum2:"+sum2);
        double avarage2=(double)sum2/sumOfElements;
        System.out.println("Avarage:"+avarage2);
    }
}
