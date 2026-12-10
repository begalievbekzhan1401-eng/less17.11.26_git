package lesson01_12;

import java.util.Scanner;

public class Smallest_element2D {
    public static void main(String[] args) {
        Scanner sc =new Scanner(System.in);
        System.out.println("print 2 by 3 array:");
        int[][] array2=new int[2][3];
        for (int i = 0; i < array2.length; i++) {
            for (int j = 0; j <array2[i].length ; j++) {
                array2[i][j]= sc.nextInt();
            }
        }
        for (int i = 0; i < array2.length; i++) {
            for (int j = 0; j <array2[i].length ; j++) {
                System.out.print(array2[i][j]+" ");
            }
            System.out.println();
        }
        int minIndex2=array2[0][0];
        for (int i = 0; i < array2.length; i++) {
            for (int j = 0; j <array2[i].length ; j++) {
                if(array2[i][j]<minIndex2){
                    minIndex2=array2[i][j];
                }
            }
        }
        System.out.println("MINIMUM:"+minIndex2);
    }
}
