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
public class LAB11 {
    public static void main(String[] args) {
        int choice;
        int nRoom;
        float room;
        float electricity, paidE = 0;
        float water, paidW = 0;
        float wifi;
        float total;
        Scanner input = new Scanner(System.in);
        
        do {       
               System.out.print("Room number : " );
               nRoom = input.nextInt();
               System.out.print("Room rental : " );
               room = input.nextFloat();
               System.out.print("Electricity bill : " );
               electricity = input.nextFloat();
               System.out.print("Water bill : " );
               water = input.nextFloat();
               System.out.print("Wifi : " );
               wifi = input.nextFloat();
                    
                    if (electricity <= 50)      
                        paidE = electricity*8 ;
       
                    else if ( electricity <= 200) {
                        paidE = (50*8)+((electricity-50)*9);
                    }
                    else  {
                        paidE = (50*8)+(150*9)+((electricity-200)*10);
                    }
        
                    if (water <= 5) {
                        paidW = water*15;
                    }
                    else if ( water <= 10) {
                        paidW = (5*15)+((water-5)*20);
                    }
                    else  {
                        paidW = (5*15)+(5*20)+((water-10)*25);
                    }
                    
                    total = room+paidE+paidW+wifi;
        
                    System.out.println(" ------------------------------------");
                    System.out.println(" Room number : "+nRoom);
                    System.out.println(" Room rental :  "+room);
                    System.out.println(" Electricity bill :  "+paidE);
                    System.out.println(" Water bill :  "+paidW);
                    System.out.println(" Wifi :  "+wifi);
                    System.out.println(" Total room :  "+total);
                    System.out.println(" ------------------------------------");
                    System.out.print("more room? (9 for more OR others for end) : ");
                    choice = input.nextInt();       
        }
        while(choice == 9);
            System.out.println(" ------------------------------------");
            System.out.println("End Program");
            
    }
}
