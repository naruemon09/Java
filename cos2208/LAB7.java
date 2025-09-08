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
public class LAB7 {
    public static void main(String[] args)  {
        int choice;
        int price = 0;
        int total = 0;
        System.out.println("    -------------- Menu --------------");
        System.out.println("Espresso (40 baht).................enter 1");
        System.out.println("Americano hot (40 baht)........enter 2");
        System.out.println("Americano iced (50 baht).......enter 3");
        System.out.println("Latte hot (50 baht).................enter 4");
        System.out.println("Matcha latte (60 baht)............enter 5");
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter a new number : " );
        choice = input.nextInt();
        
        switch (choice) {
            case 1 : 
                total = 40;
                System.out.println("======================");
                System.out.println("Espresso : "+total+" Baht");
                break;  
              
            case 2 : 
                total = 40;
                System.out.println("======================");
                System.out.println("Americano hot : "+total+" Baht");
                break;
            
            case 3 : 
                total = 50;
                System.out.println("======================");
                System.out.println("Americano iced : "+total+" Baht");
                break;   
               
            case 4 : 
                System.out.println("    -------------- Menu --------------");
                System.out.println("Plain milk...................................enter 1");
                System.out.println("Low fat milk (+5 baht)..............enter 2");
                System.out.println("Lactose free milk (+8 baht).......enter 3");
                System.out.println("Soy milk (+10 baht)..................enter 4");
                System.out.println("Almond milk (+15 baht)............enter 5");
                System.out.print("Please enter a new number : " );
                choice = input.nextInt();
                price = 50;
                    switch (choice) {
                            case 1 :
                                total = price + 0;
                                break;  
                            case 2 :
                                total = price + 5;
                                break;
                            case 3 :
                                total = price + 8;
                                break;     
                            case 4 :
                                total = price + 10;
                                break;    
                            case 5 :
                                total = price + 15;
                                break;    
                    }
                    System.out.println("======================");
                    System.out.println("Latte hot : "+price+" Baht");
                    break;
            case 5 : 
                System.out.println("    -------------- Menu --------------");
                System.out.println("Plain milk...................................enter 1");
                System.out.println("Low fat milk (+5 baht)..............enter 2");
                System.out.println("Lactose free milk (+8 baht).......enter 3");
                System.out.println("Soy milk (+10 baht)..................enter 4");
                System.out.println("Almond milk (+15 baht)............enter 5");
                System.out.print("Please enter a new number : " );
                choice = input.nextInt();
                price = 50;
                    switch (choice) {
                            case 1 :
                                total = price + 0;
                                break;  
                            case 2 :
                                total = price + 5;
                                break;
                            case 3 :
                                total = price + 8;
                                break;     
                            case 4 :
                                total = price + 10;
                                break;    
                            case 5 :
                                total = price + 15;
                                break;    
                    }        
                    System.out.println("======================");
                    System.out.println("Matcha latte : "+price+" Baht");
                    break;       
        }
        System.out.println("Total price : "+total+" Baht");
    }
}