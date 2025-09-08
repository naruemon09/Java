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
public class LAB16 {
    public static void main(String[] args)  {
        String character;
        double width;
        double length;
        double row;
        double col;
        do {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter character : " );
            character = input.next();
            System.out.print("Enter width : " );
            width = input.nextDouble();
            System.out.print("Enter length : " );
            length = input.nextDouble();
            if ((width <= 0) || (width >= 15 ) && (length <= 0) || (length >= 15 )) {
                System.out.println(" INVALID NUMBER ");
                System.out.println(" ------------------------------------");
            } 
        }
        while ((width <= 0) || (width >= 15 ) && (length <= 0) || (length >= 15 ));
        for(row = 0; row<width; row++){
            
        }
    }
}
