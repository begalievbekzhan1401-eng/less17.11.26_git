package lesson01_12;

import java.util.Scanner;

public class Find_missing_number {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("print number of elements:");
        int numberOfElements= sc.nextInt();
        int[] array=new int[numberOfElements-1];
        System.out.println("print array ");
        for (int i = 0; i < array.length ; i++) {
            array[i]= sc.nextInt();
        }
        System.out.println("your array:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
        System.out.println();
int sum=0;
        for (int i = 0; i < array.length; i++) {
            sum=sum+array[i];
        }
        int left_number=(numberOfElements*(numberOfElements+1))/2-sum;
        System.out.println("left number:"+left_number);
    }
}
