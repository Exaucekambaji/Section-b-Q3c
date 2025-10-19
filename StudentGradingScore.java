/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package vu.studentgrading;

 import java.util.Scanner;
public class StudentGradingScore {
    
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        int[] gradeCount = new int[10]; 
        int student = 1;

        while (student <= 5) {
            System.out.print("Enter score for Student " + student + " (0–100): ");
            int score = scanner.nextInt();
            int grade;
            String remark;

            if (score >= 80 && score <= 100) {
                grade = 1; remark = "Distinction";
            } else if (score >= 75) {
                grade = 2; remark = "Distinction";
            } else if (score >= 66) {
                grade = 3; remark = "Credit";
            } else if (score >= 60) {
                grade = 4; remark = "Credit";
            } else if (score >= 50) {
                grade = 5; remark = "Credit";
            } else if (score >= 45) {
                grade = 6; remark = "Credit";
            } else if (score >= 35) {
                grade = 7; remark = "Pass";
            } else if (score >= 30) {
                grade = 8; remark = "Pass";
            } else if (score >= 0) {
                grade = 9; remark = "Fail";
            } else {
                System.out.println("Invalid score! Please re-enter.");
                continue; 
            }

            System.out.println("Grade: " + grade + " - " + remark);
            gradeCount[grade]++;
            student++;
        }

        System.out.println("\n--- Grade Summary ---");
        for (int i = 1; i <= 9; i++) {
            System.out.println("Grade " + i + ": " + gradeCount[i] + " student(s)");
        }

        scanner.close();
    }
}

    

