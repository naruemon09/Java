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
public class LAB9 {
    public static void main(String[] args)  {
        int iBaht = 0;
        int iResult = 0;
        System.out.print("Please enter amount : ");
        Scanner in = new Scanner(System.in); 
        iBaht = in.nextInt();
		
        if(iBaht>0){
               iResult = iBaht / 1000;
               if(iResult > 0){
                      System.out.println("1000 : "+iResult);
                      iBaht = iBaht % 1000;
                }
	iResult = iBaht / 500;
	if(iResult > 0){
                      System.out.println("500 : "+ iResult);
                      iBaht = iBaht % 500;
	}
	iResult = iBaht / 100;
	if(iResult > 0){
                      System.out.println("100 : "+ iResult);
                      iBaht = iBaht % 100;
	}		
	iResult = iBaht / 50;
	if(iResult > 0){
                      System.out.println("50 : "+ iResult);
                      iBaht = iBaht % 50;
	}
               iResult = iBaht / 20;
	if(iResult > 0){
                      System.out.println("20 : "+ iResult);
                      iBaht = iBaht % 20;
	}
               iResult = iBaht / 10;
	if(iResult > 0){
                      System.out.println("10 : "+ iResult);
                      iBaht = iBaht % 10;
	}
               iResult = iBaht / 5;
	if(iResult > 0){
                      System.out.println("5 : "+ iResult);
                      iBaht = iBaht % 5;
	}
                 iResult = iBaht / 2;
	if(iResult > 0){
                      System.out.println("2 : "+ iResult);
                      iBaht = iBaht % 2;
	}
               iResult = iBaht / 1;
	if(iResult > 0){
                      System.out.println("1 : "+ iResult);
	}
        }
		
    }   
}
