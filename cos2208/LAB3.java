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
public class LAB3 {
    public static void main(String[] args){
        int room;
        int electricity;
        int water;
        int wifi;
        int total;
        Scanner input = new Scanner(System.in);
        System.out.print("Room rental : " );
        room = input.nextInt();
        System.out.print("Electricity bill : " );
        electricity = input.nextInt();
        System.out.print("Water bill : " );
        water = input.nextInt();
        System.out.print("Wifi : " );
        wifi = input.nextInt();
        electricity = electricity*10;
        water = water*15;
        total = room+electricity+water+wifi;
        System.out.println(" ------------------------------------");
        System.out.println(" Room rental :  "+room);
        System.out.println(" Electricity bill :  "+electricity);
        System.out.println(" Water bill :  "+water);
        System.out.println(" Wifi :  "+wifi);
        System.out.println(" Total room :  "+total);
    }
}
