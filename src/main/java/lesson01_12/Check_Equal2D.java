package lesson01_12;

import java.util.Scanner;

public class Check_Equal2D {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[][] array=new int[2][3];
        System.out.println("print 2 (2 by 3) arrays\narray 1:");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j <array[i].length ; j++) {
                array[i][j]= sc.nextInt();
            }
            System.out.println();
        }
        int[][]array2=new int[2][3];
        System.out.println("array 2:");
        for (int i = 0; i < array2.length; i++) {
            for (int j = 0; j < array2[i].length; j++) {
                array2[i][j]= sc.nextInt();
            }
            System.out.println();
        }
        System.out.println("array 1:");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j]+" ");
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("array 2:");
        for (int i = 0; i < array2.length; i++) {
            for (int j = 0; j < array2[i].length; j++) {
                System.out.print(array2[i][j]+" ");
            }
            System.out.println();
        }
boolean isEqual=true;
        for (int i = 0; i < array.length ; i++) {
            for (int j = 0; j <array[i].length ; j++) {
                if(array[i][j]!=array2[i][j]){
                    isEqual=false;
                    break;
                }
            }
        }
        if(isEqual==true){
            System.out.println("they are equal");
        }else {
            System.out.println("they are not equal");
        }
    }
}
