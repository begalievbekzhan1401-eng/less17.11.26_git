package lesson19_11;

import java.util.Random;
import java.util.Scanner;

public class Scanerinsertion {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] numbers=new int[6];
        for (int i = 0; i < numbers.length ; i++) {
            numbers[i]= sc.nextInt();
            Random random=new Random(100);
            numbers[i]=random.nextInt();


        }
        System.out.println("Array before sorting:");
        printArray(numbers);
        insertionSort(numbers);
        System.out.println("Array after sorting:");
        printArray(numbers);
    }

    private static void printArray(int[] numbers) {
        for (int i = 0; i < numbers.length; i++) {
            System.out.print(numbers[i] + " ");
        }
        System.out.println();
    }

    private static void insertionSort(int[] numbers) {
        for (int i = 1; i < numbers.length; i++) {
            int current = numbers[i];
            int j = i - 1;//8,23,43,87,4-8,23,43,87,87-
            while (j >= 0 && numbers[j] > current) {
                numbers[j + 1] = numbers[j];
                j--;
            }
            numbers[j + 1] = current;

        }
    }
}



