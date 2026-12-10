package lesson19_11;

import java.util.Scanner;

public class BubbleSort {
    private static void printArray1(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i] + " ");
        }
        System.out.println();
    }
    private static void bubbleSort(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[8];
        System.out.println("Введите 8 элементов массива:");
        for (int i = 0; i < arr.length; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("\nArray before sorting:");
        printArray1(arr);
        bubbleSort(arr);
        System.out.println("Array after sorting:");
        printArray1(arr);
    }
}
//System.out.println("Array before sorting:");
//    printArray(numbers);
//    bubblesort(numbers);
//    System.out.println("Array after sorting:");
//    printArray(numbers);
//
//}