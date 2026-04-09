package application;

import entities.Alunos;

import java.util.Locale;
import java.util.Scanner;

public class MainAlunos {
    public static void main(String[] args) {

        Locale.setDefault(Locale.US);
        Scanner sc = new Scanner(System.in);

        Alunos a = new Alunos();

        System.out.println("Name: ");
        a.name = sc.nextLine();
        System.out.println("Nota 1: ");
        a.nota1 = sc.nextDouble();
        System.out.println("Nota 2: ");
        a.nota2 = sc.nextDouble();
        System.out.println("Nota 3: ");
        a.nota3 = sc.nextDouble();


        System.out.printf("Final Grade: %.2f%n" , a.finalGrade());

        if (a.finalGrade()<60.0){
            System.out.println("FAILED");
            System.out.printf("Missing %.2f Points%n", a.missingPoints());
        }
        else{
            System.out.println("PASS");
        }
        sc.close();
    }
}
