package lesson01_12;

import java.util.Scanner;

public class Sum_and_Avarage {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("print 4x array:");
        int[] array1=new int[4];
        for (int i = 0; i < array1.length; i++) {
            array1[i]= sc.nextInt();
        }
        System.out.println("array:");
        for (int i = 0; i < array1.length; i++) {
            System.out.print(array1[i]+" ");
        }
        System.out.println();
        int sum=0;
        for (int i = 0; i < array1.length; i++) {
            sum=sum+array1[i];
        }
        System.out.println("Sum:"+ sum);
            double avarage=(double)sum/ array1.length;
        System.out.println("Avarage:"+ avarage);

            }

        }

