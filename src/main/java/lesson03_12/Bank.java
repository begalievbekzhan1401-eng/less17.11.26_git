package lesson03_12;

import java.util.Scanner;
import java.util.SequencedCollection;

public class Bank {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double limat = -200.0;
        int pasword = 6767;
        double balance = 0.0;
        boolean run = true;

        System.out.println("HELLO IT IS BEKZHAAN BANK");
        while (run == true) {
        System.out.println("1 - Withdrawal");
        System.out.println("2 - Deposit");
        System.out.println("3 - Transfer");
        System.out.println("4 - Quit");
        System.out.print("Choose  to make something!");
        System.out.println();
        int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    System.out.println("how much do you wanna whithdrawal?");
                    double cashOut = sc.nextDouble();
                    System.out.println("print password:");
                    int inputPassward1 = sc.nextInt();
                    if (inputPassward1 == pasword) {

                        if (balance - cashOut > limat) {
                            balance = balance - cashOut;
                            System.out.println("your balance:" + balance);
                            System.out.println("how much do you withdrawal:" + cashOut);
                        } else {
                            System.out.println("it is bigger than limit");
                        }
                    } else {
                        System.out.println("wrong password");
                    }
                    break;
                case 2:
                    System.out.println("how much do you wanna deposit?");
                    double cashIn = sc.nextDouble();
                    System.out.println("print password:");
                    int inputpassword2 = sc.nextInt();
                    if (inputpassword2 == pasword) {
                        balance = balance + cashIn;
                        System.out.println("your balance:" + balance);
                        System.out.println("how much do you deposit:" + cashIn);
                    } else {
                        System.out.println("wrong password");
                    }
                    break;
                case 3:
                    System.out.println("how much do you wanna transwer?");
                    double transverMoney = sc.nextDouble();
                    sc.nextLine();
                    System.out.println("for who do you wanna transwer?");
                    String name = sc.nextLine();
                    System.out.println("print password:");
                    int inpitPassword3 = sc.nextInt();
                    if (inpitPassword3 == pasword) {
                        if (balance - transverMoney > limat) {
                            balance = balance - transverMoney;
                            System.out.println("your balance:" + balance);
                            System.out.println("how much do you transvered" + transverMoney);
                        } else {
                            System.out.println("it is out of limit");
                        }
                    } else {
                        System.out.println("wrong password");

                    }
                    break;
                case 4:
                    System.out.println("good bye");
                    run=false;
                    break;
                default:
                    System.out.println("wrong opperation");
            }
        }
    }
}
