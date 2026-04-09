package application;

import entities.Account;

import java.sql.SQLOutput;
import java.util.Locale;
import java.util.Scanner;

public class MainAccount {
    public static void main(String[] args) {

        Account account;

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter Account number: ");
        int number = sc.nextInt();
        System.out.print("Enter Account Holder: ");
        sc.nextLine();
        String holder = sc.nextLine();
        System.out.print("Is there an initial deposit(y/n)? : ");
        char initial = sc.next().charAt(0);

        if (initial == 'y') {
            System.out.println("Enter  initial deposit value: ");
            double initialDeposit = sc.nextDouble();
             account = new Account(number, holder, initialDeposit);
        }
        else {
            account = new Account(number, holder);
        }

        System.out.println();
        System.out.println("Account Data: ");
        System.out.println(account);

        System.out.println();
        System.out.println("Enter deposit value: ");
        double depositValue = sc.nextDouble();
        account.deposit(depositValue);

        System.out.println("Updated account data: " + account);
        System.out.println();

        System.out.println("Enter a withdrawal value: ");
        double withdrawalValue = sc.nextDouble();
        account.withdraw(withdrawalValue);
        System.out.println("Updated account data: " + account);





        sc.close();
    }
}
