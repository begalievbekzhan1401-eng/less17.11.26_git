package lesson08_12;

import java.util.Locale;

public class BinaryString {
    public static void main(String[] args) {
        String[] text = {"E","E","A","I","R"};
        char letter = 'a';
        for (int i = 0; i < text.length; i++) {
            text[i]=text[i].toLowerCase(Locale.ROOT);
        }
        for (int i = 0; i < text.length; i++) {
            if (text[i].equals(letter)) {
                System.out.println("letter index: " + i);
            }
        }
    }
}