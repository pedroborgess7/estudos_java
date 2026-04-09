package application;

import entities.Rectangle;

import java.util.Locale;
import java.util.Scanner;

public class MainRectangle {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Rectangle r = new Rectangle();

        System.out.println("Enter rectangle width and height: ");
        r.width = sc.nextDouble();
        r.height = sc.nextDouble();

        System.out.println("AREA: " + r.area());
        System.out.println("Perimeter: " + r.perimeter());
        System.out.println("Diagonal: " + r.diagonal());


        sc.close();
    }
}
