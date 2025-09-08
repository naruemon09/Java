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
public class LAB10 {
    public static void main(String[] args) {
        double net = 0;
        double salary;
        double extra;
        double insurance;
        double alimony;
        double vat = 0;
        Scanner input = new Scanner(System.in);
        System.out.print("Please enter salary : " );
        salary = input.nextDouble();
        System.out.print("Please enter extra income : " ); 
        extra = input.nextDouble();
        System.out.print("Please enter life insurance premiums : " );
        insurance = input.nextDouble();
        System.out.print("Please enter the numder of children : " );
        alimony = input.nextDouble();
        if (insurance <= 100000) {
            insurance = insurance;
        }    
        else {
            insurance = 100000;
        }
            
        net = ((salary * 12) + extra - 60000 - insurance - (alimony * 17000.00));
       
             if (net <= 100000) {
                vat = (net * 0) / 100;
            }
            else if (net <= 300000) {
                vat = ((net - 100000) * 5) / 100;
            }
            else if (net <= 500000) {
                vat = ((200000 * 5) + ((net - 300000) * 10)) / 100;
            }
            else if (net <= 1000000) {
                vat = ((200000 * 5) + (200000 * 10) + ((net - 500000) * 15)) / 100;
            }
            else if (net > 1000000) {
                vat = ((200000 * 5) + (200000 * 10) + (500000 * 15) + ((net - 1000000) * 20)) / 100;
            }
             
            System.out.println("========================");
            System.out.println("Net : "+net);
            System.out.println("Vat : "+vat);      
    }
}

