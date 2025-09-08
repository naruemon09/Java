package cos2208;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */


/**
 *
 * @author nongw
 */
import java.util.Scanner;
public class LAB1 {
    public static void main(String[] args){
               double money_baht;
               double money_other;
               int baht;
               double other;
               double A;
               Scanner input = new Scanner(System.in);
               System.out.println("Please enter the exchange rate. ");
               System.out.print("Amount of baht : ");
               money_baht = input.nextDouble();
               System.out.print("Equivalent to foreign currencies : ");
               money_other = input.nextDouble();
	System.out.print("Please enter the amount of baht you want to exchange : ");
               baht = input.nextInt();
               A = money_baht / money_other;
               other = baht / A;
               System.out.println("Calculation results are in foreign currencies : "+other);
    }
}
