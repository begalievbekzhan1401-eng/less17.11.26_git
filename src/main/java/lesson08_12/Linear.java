package lesson08_12;

public class Linear {
    public static void main(String[] args) {
        int[]array={6,83,45,23,5};
        int target =2;
        for (int i = 0; i < array.length ; i++) {
            if(array[i]==target){
                System.out.println("target index:"+i);
            }
        }
        System.out.println("there is no number like this");
    }
}
