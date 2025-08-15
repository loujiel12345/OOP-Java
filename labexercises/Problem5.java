/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package labexercises;

import java.util.Scanner;

/**
 *
 * @author User
 */
public class Problem5 {
    
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        //to accept user input
        
        System.out.println("Input first number: ");
        int firstNum = sc.nextInt();
        System.out.println("Input second numebr: ");
        int secondNum = sc.nextInt();
        
    
        // Calculate the product
        int product = firstNum * secondNum;

        // Display the result
        System.out.println(firstNum + " x " + secondNum + " = " + product);
        
        //Close the scanner
        sc.close();
    }
}
 
    
    

