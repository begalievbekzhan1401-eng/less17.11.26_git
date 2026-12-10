package lesson08_12;

public class BinarySearching {
    public static void main(String[] args) {
        int[] array = {8,3,66,12,6,1};
        int target = 67;
        System.out.println(search(array,target));

    }

    static int search(int[] array, int target) {
        int startPoint = 0;
        int endPoint = array.length - 1;
        while (startPoint <= endPoint) {
            int mid = startPoint+(endPoint - startPoint) / 2;

            if (array[mid] > target) {
                endPoint = mid - 1;
            } else if (array[mid] < target) {
                startPoint = mid + 1;
            } else {
                System.out.println("your target index is:");
                return mid;
            }
        }
        return -1;
    }
}
