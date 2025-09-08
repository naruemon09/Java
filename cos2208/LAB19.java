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
public class LAB19 {
    public static void main(String args [ ])    {   
        String character;
        int width;
        int length;
        Scanner input = new Scanner(System.in);
        System.out.print("Enter character : " );
        character = input.next();  
       
        do {
            System.out.print("Enter width : " );
            width = input.nextInt();
            if ((width <= 0) || (width > 15 )) {
                System.out.println(" INVALID NUMBER ");
                System.out.println(" ------------------------------------");
            } 
        }
        while ((width <= 0) || (width > 15 ));
        
        do {
            System.out.print("Enter length : " );
            length = input.nextInt();
            if ((length <= 0) || (length > 15 )) {
                System.out.println(" INVALID NUMBER ");
                System.out.println(" ------------------------------------");
            } 
        }
        while ((length <= 0) || (length > 15 ));
        showLine(character , width , length);
    }
 
    
    public static void showLine(String character , int width , int length)   {
        int row;
        int col;
        for ( row = 1; row <= width; row++ ) {
            for ( col = 1; col <= length; col++) {
                if (row == 1 || row == width || col == 1 || col == length) {
                    System.out.print(character) ;
                }  
                else
                    System.out.print("  ");
            } 
            System.out.println( );   
        }
    }
}

