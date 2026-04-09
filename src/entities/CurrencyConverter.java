package entities;

public class CurrencyConverter {

   public static double IOF = 0.06;

   public static double dollarToReal(double dollarPrice,double amount){
       double total = dollarPrice*amount;
       return total + (total * IOF);
   }



}
