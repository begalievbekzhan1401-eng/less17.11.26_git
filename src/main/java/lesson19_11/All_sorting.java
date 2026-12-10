package lesson19_11;

import java.util.Scanner;

public class All_sorting {
    private static void printArray(int[] array){
        for (int i = 0; i < array.length ; i++) {
            System.out.print(array[i]+" ");
        }
        System.out.println();
    }
    private static void selectoin_sorting(int[] array){
        for (int i = 0; i < array.length-1; i++) {
            int minIndex=i;
            for (int j = i+1; j < array.length ; j++) {
                if (array[minIndex]>array[j]){
                    minIndex=j;
                }
            }
            int temp=array[i];
            array[i]=array[minIndex];
            array[minIndex]=temp;
        }
    }
    private static void bubble_sorting(int[]array){
        for (int i = 0; i < array.length-1; i++) {
            for (int j = 0; j < array.length-1-i; j++) {
                if(array[j]>array[j+1]){
                    int temp=array[j];
                    array[j]=array[j+1];
                    array[j+1]=temp;
                }
            }

        }
    }

    private static void insertion_sorting(int[] array){
        for (int i = 1; i < array.length; i++) {
            int current=array[i];
            int j=i-1;
            while (j>=0&& array[j]>current){
                array[j+1]=array[j];
                j--;
            }
            array[j+1]=current;
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] array = new int[5];
        for (int i = 0; i < array.length; i++) {
            array[i] = sc.nextInt();
        }
        System.out.println("array before sorting:");
        printArray(array);
        insertion_sorting(array);
        System.out.println("array after sorting:");
        printArray(array);

    }
}
