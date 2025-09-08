/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package cos2208;

/**
 *
 * @author nongw
 */
import java.util.Scanner;
public class LAB4 {
    public static void main(String[] args){
               int money;
               Scanner input = new Scanner(System.in);
	System.out.print("Please enter amount : ");
               money = input.nextInt();
                
	int b1000 = money / 1000;
	int bm1000 = money % 1000;
	System.out.println(" 1000 :  "+b1000);
                
	int b500 = bm1000 / 500;
	int bm500 = bm1000 % 500;
               System.out.println(" 500 : "+b500);
		
	int b100 = bm500 / 100;
	int bm100 = bm500 % 100;
               System.out.println(" 100 : "+b100);
		
	int b50 = bm100 / 50;
	int bm50 = bm100 % 50;
	System.out.println(" 50 : "+b50);
		
	int b20 = bm50 / 20;
	int bm20 = bm50 % 20;
	System.out.println(" 20 : "+b20);
		
	int b10 = bm20 / 10;
	int bm10 = bm20 % 10;
	System.out.println(" 10 : "+b10);
		
	int b5 = bm10 / 5;
	int bm5 = bm10 % 5;
	System.out.println(" 5 : "+b5);
		
	int b2 = bm5 / 2;
	int bm2 = bm5 % 2;
	System.out.println(" 2 : "+b2);
		
	int b1 = bm2 / 1;
	int bm1 = bm2 % 1;
	System.out.println(" 1 : "+b1);
        }
}
