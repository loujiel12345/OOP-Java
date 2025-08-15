package labexercises;


import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author User
 */
public class Problem6 {
    public static void main(String[] args) {
      Scanner scanner = new Scanner(System.in);
      
            // Input first number 
            System.out.print("Input first number: ");
            int num1 = scanner.nextInt();
            
            System.out.print("Input second number: ");
            int num2 = scanner.nextInt();
            
            // Operations
            int sum = num1 + num2;
            int difference = num1 - num2;
            int product = num1 * num2;
            int quotient = num1 / num2;
            int remainder = num1 % num2;
            
            // Output
            System.out.println(num1 + " + " + num2 + " = " + sum);
            System.out.println(num1 + " - " + num2 + " = " + difference);
            System.out.println(num1 + " x " + num2 + " = " + product);
            System.out.println(num1 + " / " + num2 + " = " + quotient);
            System.out.println(num1 + " mod " + num2 + " = " + remainder);
        }
    }


