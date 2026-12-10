package lesson24_11;

public class Lab11_task3 {
    public static void main(String[] args) {
        int[][] array={
                {11, 22, 33},
                {44, 55, 66},
                {77, 88, 99}
        };
        int count=0;
        for (int i = 0; i < array.length ; i++) {
            for (int j = 0; j <array[i].length ; j++) {
                if(array[i][j]%2==1){
                    count++;
                }
            }
        }
        System.out.println(count);
    }
}
