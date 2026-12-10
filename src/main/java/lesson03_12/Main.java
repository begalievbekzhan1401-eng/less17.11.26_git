package lesson03_12;

public class Main {
    public static void main(String[] args) {
        Account my_account=new Account();
        Transfer bank_app=new Transfer();
        if(bank_app.login(my_account)==true){
            bank_app.menu(my_account);
        }
    }
}
