package lesson01_12;

import java.util.Scanner;

public class Check_Equal {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("print 2 arrays 4 by 1\n array 1:");
        int[]array1=new int[4];
        for (int i = 0; i < array1.length ; i++) {
            array1[i]= sc.nextInt();
        }
        System.out.println("array 2:");
        int[]array2=new int[4];
        for (int i = 0; i < array2.length ; i++) {
            array2[i]= sc.nextInt();
        }
        System.out.println("Array 1:");
        for (int i = 0; i < array1.length; i++) {
            System.out.print(+array1[i]+" ");
        }
        System.out.println();
        System.out.println("Array 2:");
        for (int i = 0; i < array2.length; i++) {
            System.out.print(array2[i] + " ");
        }
        System.out.println();
        boolean isEqual=true;
        for (int i = 0; i < array1.length; i++) {
            if(array1[i]!=array2[i]){
                isEqual=false;
                break;
            }
        }
        if(isEqual==true){
            System.out.println("they are equal");
        }else {
            System.out.println("they are not equal");
        }
    }
}
