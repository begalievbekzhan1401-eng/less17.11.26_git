package lesson03_12;

import java.util.Scanner;

public class Transfer {
    Scanner sc = new Scanner(System.in);

    public boolean login(Account account) {
        System.out.println("Print your login:");
        String login_input = sc.nextLine();
        System.out.println("Print password:");
        int password_input = sc.nextInt();
        if (password_input == account.password && login_input.equals(account.login)) {
            System.out.println("Great!");
            return true;
        }else {
            System.out.println("Wrong login or password");
            return false;
        }
    }
    private void showBalance(Account account){
        System.out.println("Your balance:"+account.balance);
    }
    private void withdrawalMoney(Account account){
        System.out.println("How much do yoi wanna withdrawal?");
        double withdrawalInput= sc.nextDouble();
        if(account.balance-withdrawalInput> account.limit){
            account.balance= account.balance-withdrawalInput;
            System.out.println("How much do you took:"+withdrawalInput);
        }else {
            System.out.println("It is out of limit");
        }
    }
    private void depositMoney(Account account){
        System.out.println("How much do you wanna deposit?");
        double depositeInput= sc.nextDouble();
        account.balance= account.balance+depositeInput;
    }
    private void transferMoney(Account account){
        sc.nextLine();
        System.out.println("For who do you wanna transfer?");
        String name= sc.nextLine();
        System.out.println("How much do you wanna transfer?");
        double transferMoney= sc.nextDouble();
        if(account.balance-transferMoney> account.limit){
            account.balance=account.balance-transferMoney;
            System.out.println("You transfered:"+transferMoney+" for:"+ name);
        }else {
            System.out.println("It is out of limit");
        }

    }

    public void menu(Account account){
        boolean run=true;
        while (run == true) {
        showBalance(account);
        System.out.println("1 - Balance");
        System.out.println("2 - Withdrawal");
            System.out.println("3 - Deposit");
            System.out.println("4 - Transfer");
            System.out.println("5 - Quit");
            System.out.print("Choose to make something!");
            int choice = sc.nextInt();
            switch (choice) {
                case 1:
                    showBalance(account);
                    break;
                case 2:
                    withdrawalMoney(account);
                    break;
                case 3:
                    depositMoney(account);
                    break;
                case 4:
                    transferMoney(account);
                    break;
                case 5:
                    System.out.println("Good bye!");
                    run=false;
                    break;
                default:
                    System.out.println("!Wrong opperation");
            }
            }

    }

}
