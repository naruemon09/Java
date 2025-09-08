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
public class LAB2 {
    public static void main(String[] args){
        float food;
        float discount;
        float price;
        float A,B,C;
        Scanner input = new Scanner(System.in);
        System.out.print("Get the total food cost : " );
        food = input.nextFloat();
        System.out.print("Get discount % : " );
        discount = input.nextFloat();
        A = food*(100-discount)/100;
        B = (A*10)/100;
        C = ((A+B)*7)/100;
        price = A+B+C;
        System.out.println(" --------------------------");
        System.out.println(" Price :  "+A);
        System.out.println(" service charge :  "+B);
        System.out.println(" VAT :  "+C);
        System.out.println(" Net Price :  "+price);
    }
}
