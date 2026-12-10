
private static void selectionSort(int[] numbers) {
    for (int i = 0; i < numbers.length-1; i++) {
        int minIndex=i;
        for (int j = i+1; j < numbers.length; j++) {
            if(numbers[j]<numbers[minIndex]){
                minIndex=j;
            }
        }
        int temp=numbers[i];
        numbers[i]=numbers[minIndex];
            numbers[minIndex]=temp;
    }
}
private static void printArray(int[]numbers){
    for (int i = 0; i < numbers.length; i++) {
        System.out.print(numbers[i]+ " ");
    }
    System.out.println();
}
public static void main(String[] args) {
    int[] numbers={2,6,1,8,99,9,41};
    System.out.println("Array before sorting: ");
    printArray(numbers);
    selectionSort(numbers);
    System.out.println("Array after sorting: ");
    printArray(numbers);
}
//static void selectionSort
//    int[] number={2,6,1,8,99,8,41};
//    for (int i = 0; i < number.length; i++) {
//        int minimum = i;
//            for (int j = 1; j < number.length; j++) {
//                if (number[j]< number[minimum]) {
//                    minimum = j;
//                }
//            }
//            int temp=number[i];
//            number[i]=number[minimum];
//            number[minimum]=temp;
//
//        }
//    System.out.println();
//    }
//
//
