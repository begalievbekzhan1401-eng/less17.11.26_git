package lesson08_12;

public class LinearStringArray {
    private boolean searchingLetter(String text, char target){
        for (int i = 0; i < text.length(); i++) {
            if(text.charAt(i)==target){
                return true;
            }
        }return false;
    }
    public static void main(String[] args) {
        LinearStringArray obj=new LinearStringArray();
        System.out.println(obj.searchingLetter("EEAIR", 'a'));
    }
}
