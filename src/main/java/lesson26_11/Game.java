package lesson26_11;

import java.util.Scanner;

public class Game {
    public static void main(String[] args) {
        Scanner scanner=new Scanner(System.in);
        System.out.println("It is \"Tamagochi\" ");
        System.out.println("instruction: \nhunger-100=die\nenergy-0=die\nmood-0=die");
        System.out.println("Print name of your pet:");
        String petName= scanner.next();
        Pet myPet =new Pet();
        myPet.name=petName;
        while (myPet.isAlive()==true){
            myPet.status();
            System.out.println("1 — feed");
            System.out.println("2 — play");
            System.out.println("3 — sleep");
            System.out.println("4 — do nothing");
            System.out.println("5 — exit");
            System.out.print("Choose from:1-5: ");
            int choice= scanner.nextInt();
            switch (choice){
                case 1:
                    myPet.feed();
                    break;
                case 2:
                    myPet.play();
                    break;
                case 3:
                    myPet.sleep();
                    break;
                case 4:
                    System.out.println("Just resting");
                    break;
                case 5:
                    System.out.println("Good bye!");
                    return;
                default:
                System.out.println("invalid number");
                continue;
            }
            myPet.tick();
        }
        myPet.status();
        System.out.println("Game is over your Pet died!((");
    }
}
