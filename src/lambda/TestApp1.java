package lambda;

import java.util.Scanner;

public class TestApp1 {

    public static void main(String[] args) {

        Calc calc = () ->
        {
            Scanner sc = new Scanner(System.in);
            int a,b;
            System.out.println("Enter no1 : ");
            a = sc.nextInt();
            System.out.println("Enter no2 : ");
            b = sc.nextInt();

            System.out.println("Sum = " + (a+b));
        };

        calc.calculator();
    }
    // implement same for NR-WA , WR-NA , WR-WA
}
