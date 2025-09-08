/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cos2208;

import java.util.Scanner;

/**
 *
 * @author nongw
 */
public class LAB12 {
    public static void main(String[] args)  {
        int choice;
        double rectangle;
        double triangle;
        double circle;
        double width = 0;
        double length = 0;
        double high = 0;
        double base = 0;
        double radius = 0; 
        Scanner input = new Scanner(System.in);
        
        do {
        System.out.println("    -------------- Menu --------------");
        System.out.println("calculate Rectangle area.....enter 1");
        System.out.println("calculate Triangle area........enter 2");
        System.out.println("calculate Circle area............enter 3");
        System.out.print("Please enter a new number : " );
        choice = input.nextInt();
        
            switch (choice) {
                case 1 : 
                    System.out.println(" ------------------------------------");
                    System.out.print("width : " );
                    width = input.nextDouble();
                    System.out.print("length : " );
                    length = input.nextDouble();
                    rectangle = width * length;
                    System.out.println("Area rectangle : "+rectangle);
                    break;  

                case 2 : 
                    System.out.println(" ------------------------------------");
                    System.out.print("high : " );
                    high = input.nextDouble();
                    System.out.print("base : " );
                    base = input.nextDouble();
                    triangle = 0.5 * high * base;
                    System.out.println("Area triangle : "+triangle);
                    break;  

                case 3 : 
                    System.out.println(" ------------------------------------");
                    System.out.print("radius : " );
                    radius = input.nextDouble();
                    circle = 3.14159 * radius*radius;
                    System.out.println("Area triangle : "+circle);
                    break;

                default :
                    System.out.println("INVALID CHOICE");
                    System.out.println(" ------------------------------------");
                    System.out.println("Please enter a new number" );
            }
        }
        while ( choice > 3 || choice < 1);
    }
}
