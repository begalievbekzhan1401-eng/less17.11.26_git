package lesson24_11;

public class Lab11_task4 {
    public static void main(String[] args) {
        int[][] array={
                {11, 22, 33},
                {44, 55, 66},
                {77, 88, 99}
        };
        int count_odd=0;
        int count_even=0;
        for (int i = 0; i < array.length ; i++) {
            for (int j = 0; j <array[i].length ; j++) {
                if(array[i][j]%2==1){
                    count_odd++;
                } else if (array[i][j]%2==0) {
                    count_even++;
                }
            }
        }
        System.out.println("Odd:"+count_odd);
        System.out.println("Even:"+count_even);
    }
}
