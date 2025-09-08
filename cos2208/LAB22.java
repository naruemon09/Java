/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package lab_4;

import java.util.Scanner;

/**
 *
 * @author nongw
 */
public class LAB22 {
    public static void main(String[] args)  {
        for (int i = 0; i <= 9; i++) {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter student ID : " );
            double id = input.nextDouble();
            double homework = Homework();
            double report = Report();
            double quiz = Quiz();
            double exam = Exam();
            double score = homework + report + quiz + exam;
 
            System.out.println("==========================");
            System.out.println("Score : "+score);

            if (score >= 90) {
                System.out.println("Grade A");
                System.out.println("==========================");
            }
            else if (score >= 80) {
                System.out.println("Grade B");
                System.out.println("==========================");
            }
            else if (score >= 60) {
                System.out.println("Grade C");
                System.out.println("==========================");
            }
            else if (score >= 50) {
                System.out.println("Grade D");
                System.out.println("==========================");
            }
            else {
                System.out.println("Grade F");
                System.out.println("==========================");
            }
        }
    }
    
    public static double Homework()   {
        double homework;
        do {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter homework : " );
            homework = input.nextDouble();
            if (homework < 0 || homework > 20) {
                System.out.println("INVALIN SCORE");
            }
        }while (homework < 0 || homework > 20);
        return homework;
    }
    
    public static double Report()   {
        double report;
        do {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter report : " );
            report = input.nextDouble();
            if (report < 0 || report > 10) {
                System.out.println("INVALIN SCORE");
             }
        }while (report < 0 || report > 10);
        return report;
    }
    
    public static double Quiz()   {
        double quiz;
        do {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter quiz : " );
            quiz = input.nextDouble();
            if (quiz < 0 || quiz > 30) {
                System.out.println("INVALIN SCORE");
             }
        }while (quiz < 0 || quiz > 30);
        return quiz;
    }
    
    public static double Exam()   {
        double exam;
        do {
            Scanner input = new Scanner(System.in);
            System.out.print("Enter exam : " );
            exam = input.nextDouble();
            if (exam < 0 || exam > 40) {
                System.out.println("INVALIN SCORE");
             }
        }while (exam < 0 || exam > 40);
        return exam;
    }   
}
