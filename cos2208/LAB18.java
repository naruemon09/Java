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
public class LAB18 {
    public static void main(String args [ ])    { 
        int number = getNumber( ) ;
        multiply12(number) ; 
    }
    
    public static int getNumber( ) {
        int number;
        do {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter number (greater than 10 andnot greater than 30) : " );
            number = input.nextInt();
            if((number <= 10) || (number > 30 )) {
                System.out.println(" ------------------------------------");
                System.out.println("Please enter a new number" );
            } 
        }
        while((number <= 10) || (number > 30 ));
        return number;
    }
    
    public static void multiply12( int digit )  {
        for (int i=1; i<=12; i++) {
            System.out.println(digit+" x "+i+" = "+(digit*i) );
        }
    }   
}
