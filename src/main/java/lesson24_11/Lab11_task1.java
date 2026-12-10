package lesson24_11;

public class Lab11_task1 {
    public static void main(String[] args) {
        int[][] array= {
                {11, 22, 33},
                {44, 55, 66},
                {77, 88, 99}
        };
        int sum=0;
        for (int i = 0; i < array.length ; i++) {
            for (int j = 0; j < array[i].length; j++) {
                sum=sum+array[i][j];
            }
        }
        System.out.println(sum);
    }
}

