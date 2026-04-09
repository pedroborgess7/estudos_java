package application;

import entities.CurrencyConverter;

import java.util.Locale;
import java.util.Scanner;

public class MainCurrency {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        System.out.println("What is the dollar Price?" );
        double dollarPrice = sc.nextDouble();

        System.out.println("How many dollar will be bought?"  );
        int dollarAmount = sc.nextInt();

        double result = CurrencyConverter.dollarToReal(dollarPrice,dollarAmount);

        System.out.printf("Amount to be paid in reais = %.2f%n" ,  result);

        sc.close();

    }
}
