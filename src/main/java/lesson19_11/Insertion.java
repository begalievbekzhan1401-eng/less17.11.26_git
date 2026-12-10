package lesson19_11;

public class Insertion {
    public static void main(String[] args) {
        int[] numbers = {23, 8, 43, 87, 4};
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

    private static void insertionSort(int[] array) {
        for (int i = 1; i < array.length ; i++) {
            int current=array[i];
            int j=i-1;
            while (j>=0&& array[j]>current){
                array[j+1]=array[j];
                j--;
            }
            array[j+1]=current;

        }
    }
}

