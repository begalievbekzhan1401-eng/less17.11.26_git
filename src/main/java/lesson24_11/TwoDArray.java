package lesson24_11;

public class TwoDArray {
    public static void main(String[] args) {

        int[][] array = {
                {1, 2, 3, 4, 5},
                {1, 2, 5, 2},
                {3, 5, 3}
        };
        int a = array.length;
        System.out.println(a);
        System.out.println(array[1].length);
        for (int i = 0; i < array.length; i++) {
            for (int j = 0; j < array[i].length; j++) {
                System.out.print(array[i][j]+" ");

            }
            System.out.println();
        }
    }
}