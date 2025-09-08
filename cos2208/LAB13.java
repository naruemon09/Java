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
public class LAB13 {
    public static void main(String[] args)  {
        int id;
        int homework;
        int report;
        int quiz;
        int exam;
        
        Scanner input = new Scanner(System.in);
        System.out.print("Enter student ID : " );
        id = input.nextInt();
        System.out.print("Enter homework : " );
        homework = input.nextInt();
        System.out.print("Enter report : " );
        report = input.nextInt();
        System.out.print("Enter quiz : " );
        quiz = input.nextInt();
        System.out.print("Enter exam  : " );
        exam = input.nextInt();
        
        if (homework >= 20) {
            System.out.println("INVALIN SCORE");
        }
    }
}
