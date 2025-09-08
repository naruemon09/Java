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
public class LAB15 {
    public static void main(String[] args)  {
        int a;
        do {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter number (greater than 10 andnot greater than 30) : " );
            a = input.nextInt();
            if((a <= 10) || (a >= 30 )) {
                System.out.println(" ------------------------------------");
                System.out.println("Please enter a new number" );
            } 
        }
        while((a <= 10) || (a >= 30 ));
        for (int i=1; i<=12; i++) {
            System.out.println(a+" x "+i+" = "+(a*i) );
        }
    }
}
