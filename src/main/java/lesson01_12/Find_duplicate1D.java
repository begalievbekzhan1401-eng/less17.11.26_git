package lesson01_12;

import java.util.Scanner;

public class Find_duplicate1D {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        int[] array=new int[5];
        System.out.println("print 5x array:");
        for (int i = 0; i < array.length ; i++) {
            array[i]= sc.nextInt();
        }
        System.out.println("your array:");
        for (int i = 0; i < array.length; i++) {
            System.out.print(array[i]+" ");
        }
        System.out.println();
        boolean hasDublicate=false;
        System.out.print("Dublicates:");

        for (int i = 0; i < array.length; i++) {
            for (int j = i+1; j < array.length; j++) {
                if(array[i]==array[j]){
                    hasDublicate=true;
                    System.out.print(array[i]+" ");
                }
            }

            }
        if(hasDublicate==false){
            System.out.println("no dublicate");
        }
    }
}
