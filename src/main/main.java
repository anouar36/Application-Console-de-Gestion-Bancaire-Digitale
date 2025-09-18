package main;
import entity.Account;
import entity.User;
import service.AccountService;
import service.AuthService;
import service.UserService;
import java.util.ArrayList;

import java.math.BigDecimal;
import java.rmi.registry.Registry;
import java.util.List;
import java.util.Scanner;

public class main {

    private static Scanner scanner = new Scanner(System.in);
    private static User user = null;

    public static void main(String[] args) {
        System.out.println("1. Login User");
        System.out.println("2. Register User");
        String choice = scanner.nextLine();


        switch (choice) {
            case "1":  login();
            if(user != null) {
                menu();
            }

            break;
            case "2": register();
            UserService userService = new UserService();
            userService.printUsers();
                break;
                default:
        }
    }
    public static void login(){

        UserService userService = new UserService();

        while( user==null ) {
            System.out.println("please enter your username");
            String username = scanner.next();
            System.out.println("please enter your password");
            String password = scanner.next();

             user = userService.login(username, password);
            if (user != null) {
                System.out.println("user logged in successfully");
                //user=user;
            } else {
                System.out.println("Login failed try again !");
            }
        }

    }
    public static void register(){
        int key =0;
        UserService userService = new UserService();


            System.out.println("please enter your username");
            String username = scanner.next();
            System.out.println("please enter your password");
            String password = scanner.next();
            System.out.println("please enter your adresse");
            String adresse = scanner.next();
            System.out.println("please enter your account Balance");
            double accountBalance = scanner.nextDouble();


            User user = userService.Regester( username, password, adresse, accountBalance );
            if ( user != null ) {
                System.out.println("user Regestred  successfully");
            }else{
                System.out.println("Regester failed try again !");
            }





    }
    public static void menu(){

        boolean ranning = true;
        while (ranning){
        System.out.println("1. show profile");
        System.out.println("2. Creat account");
        System.out.println("3. show account");
        System.out.println("4. Deposit");
        System.out.println("5. Withdraw");
        System.out.println("6. Transfer");
        System.out.println("7. Transaction history");
        System.out.println("8. Update profile");
        System.out.println("9. Change password");
        System.out.println("10. Close account");

        System.out.println("4. Exit");
        int choice1 = scanner.nextInt();
        switch (choice1) {
            case 1: showProfile();
                    waitForMenu();
                break;
            case 2: createAccount();
                    waitForMenu();
                break;
            case 3: showAccount();
                    waitForMenu();
                break;
            case 4:
                    //deposit();
                    waitForMenu();
                break;
            case 5: //withdraw();
                waitForMenu();
                break;
            case 6: //transfer();
                waitForMenu();
                break;
            case 7: //transactionhistory();
                waitForMenu();
                break;
            case 8: updateProfile();
                waitForMenu();
                break;
            case 9: ChangePassword();
                waitForMenu();
                break;
            case 10: System.out.println("Goodbye!");
                ranning = false;
                break;
                default:
        }
      }

    }
    public static void showProfile(){

        System.out.println("username : "+user.getNom());
        System.out.println("password : "+user.getPassword());
        System.out.println("adresse  : "+user.getAdresse());


    }
    public static void showAccount(){
        AccountService accountService = new AccountService();
        List<Account> accountList =  accountService.printAccountsOfUser(user.getId());
        for( Account account : accountList ){
            System.out.println("Owner User Id : "+account.getOwnerUserId());
            System.out.println("RIB : "+account.getRib());
            System.out.println("Balance : "+account.getBalance());
            System.out.println("isActive : "+account.isActive());
            System.out.println("date creation "+account.getCreatedAt());
            System.out.println("\n");

        }
    }
    public static void createAccount(){
        AccountService accountService = new AccountService();
        System.out.print("please enter your account balance:");
        BigDecimal accountBalance = scanner.nextBigDecimal();
        Account account = accountService.createAccount(user.getId(),accountBalance);




    }
    public static void waitForMenu() {
        System.out.println(" if you want to go back to menu click B ");
        String input = scanner.next();
    }
    public static void updateProfile(){
        UserService userService = new UserService();
        System.out.println("1. update email");
        System.out.println("2. update address");
        String choice = scanner.next();
        if(choice.equals("1")){
            System.out.println("2. entre nouvelle email");
            String email = scanner.next();
            boolean update= userService.updateUsername(email, user.getId());
            if(update){
                System.out.println("Email updated successfully");
            }else{
                System.out.println("Email failed try again !");
            }
        }else{
            System.out.println("2. entre nouvelle address");
            String address = scanner.next();

            boolean update= userService.updateAdresse(address, user.getId());
            if(update){
                System.out.println("Adress updated successfully");
            }else{
                System.out.println("Adress failed try again !");
            }

        }
    }
    public static void ChangePassword(){
        AuthService authService = new AuthService();
        while(true){
        System.out.println("Enter new password");
        String newPassword = scanner.next();

        if(newPassword.length() < 6){
            System.out.println("Password should be at least 6 characters");
        }else{
            boolean chanage =  authService.chnagePassword(newPassword , user.getId());
            System.out.println("Password changed successfully");
            break;
        }
        }



    }
    public void TransactionHistory(){}
    public void Transfer(){}
    public void Withdraw(){}
    public void Deposit(){}
    public void CloseAccount(){}



}
