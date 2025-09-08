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
public class LAB17 {
    public static void main(String args [])    { 
        int number = getNumber( ) ;
        int result = calFactorial(number) ;
        System.out.println( number + "! = " + result ) ; 
    }
    
    public static int getNumber()  {
        int number;
         do {
             Scanner input = new Scanner(System.in);
             System.out.print("Enter number : " );
            number = input.nextInt();
            if ((number < 1) || (number > 10 )) {
                System.out.println(" wrong number  ");
                System.out.println(" ------------------------------------");
            } 
        }
        while ((number < 1) || (number > 10 ));
        return number;
    }
    
    public static int calFactorial( int digit) { 
        int result = 1;
        for (int i = 1; i <= digit; i++) {
            result = result * i;
        }
        return result;
    }
}
