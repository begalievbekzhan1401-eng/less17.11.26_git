package lesson01_12;

import java.util.Scanner;

public class Find_missing_number2D {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("print row and column for the array: ");
        int row= sc.nextInt();
        int column= sc.nextInt();
        int[][] array=new int[row][column];
        int sum=0;
        System.out.println("print numbers of the array;");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j]= sc.nextInt();
                sum=sum+array[i][j];
            }
        }
        System.out.println("your array:");
        for (int i = 0; i < array.length ; i++) {
            for (int j = 0; j <array[i].length ; j++) {
                System.out.print(array[i][j]+" ");
            }
            System.out.println();
        }
        int amountOfElements=row*column+1;
        int left_number=(amountOfElements*(amountOfElements+1)/2)-sum;
        System.out.println("left number:"+left_number);
    }
}
