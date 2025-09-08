/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_4;

import java.util.Scanner;

/**
 *
 * @author nongw
 */
public class LAB21 {
    public static void main(String[] args)  {
        int choice;
        do {
        System.out.println("    -------------- Menu --------------");
        System.out.println("calculate Rectangle area.....enter 1");
        System.out.println("calculate Triangle area........enter 2");
        System.out.println("calculate Circle area............enter 3");
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter a new number : " );
        choice = input.nextInt();
        }
        while ( choice > 3 || choice < 1);
            switch (choice) {
                case 1 : 
                    Rectangle();
                    break;  
                case 2 : 
                    Triangle();
                    break;  
                case 3 : 
                    Circle();
                    break;
            }    
    }
    
    public static void Rectangle()   {
        double rectangle , width , length;
        Scanner input = new Scanner(System.in);
        System.out.println(" ------------------------------------");
        System.out.print("width : " );
        width = input.nextDouble();
        System.out.print("length : " );
        length = input.nextDouble();
        rectangle = width * length;
        System.out.println("Area rectangle : "+rectangle);
    }
    
    public static void Triangle()   {
        double triangle , high , base;
        Scanner input = new Scanner(System.in);
        System.out.println(" ------------------------------------");
        System.out.print("high : " );
        high = input.nextDouble();
        System.out.print("base : " );
        base = input.nextDouble();
        triangle = 0.5 * high * base;
        System.out.println("Area triangle : "+triangle);
    }
    
    public static void Circle()   {
        double circle , radius;
        Scanner input = new Scanner(System.in);
        System.out.println(" ------------------------------------");
        System.out.print("radius : " );
        radius = input.nextDouble();
        circle = 3.14159 * radius*radius;
        System.out.println("Area triangle : "+circle);
    }    
}
