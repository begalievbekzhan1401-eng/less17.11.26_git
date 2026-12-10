package lesson01_12;

import java.util.Scanner;

public class Smallest_element {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("print 4x array:");
        int[] array1=new int[4];
        for (int i = 0; i < array1.length; i++) {
            array1[i]= sc.nextInt();
        }
        int minIndex=0;
        for (int i = 1; i < array1.length; i++) {
            if (array1[i]<array1[minIndex]){
                minIndex=i;
            }
        }
        System.out.println("MINIMUM:"+array1[minIndex]);

    }
}
