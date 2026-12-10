package lesson01_12;

import java.util.Scanner;
import java.util.SequencedCollection;

public class Find_duplicate2D {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("print number of rows:");
        int row= sc.nextInt();
        System.out.println("print number of columns:");
        int column= sc.nextInt();
        int[][] array=new int[row][column];
        System.out.println("print numbers for array:");
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                array[i][j]= sc.nextInt();
            }
            System.out.println();
        }
        System.out.println();
        System.out.println("your array:");
        for (int i = 0; i < array.length ; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j]+" ");
            }
            System.out.println();
        }
        int totalSize=row*column;
        int index=0;
        int[] checkArray=new int[totalSize];
        for (int i = 0; i < array.length ; i++) {
            for (int j = 0; j < array[i].length; j++) {
                checkArray[index]=array[i][j];
                index++;
            }
        }
        System.out.println("Duplicate:");
        boolean has_duplicate=false;
        for (int i = 0; i < checkArray.length; i++) {
            for (int j = i+1; j <checkArray.length ; j++) {
                if(checkArray[i]==checkArray[j]){
                    has_duplicate=true;
                    System.out.print(checkArray[j]+" ");
                }
            }
        }
        System.out.println();
        if(has_duplicate==false){
            System.out.println("no duplicates");
        }

    }
}
