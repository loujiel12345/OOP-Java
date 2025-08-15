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
public class Problem10 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Input an integer: ");
        int number = sc.nextInt();

        int sum = 0;
        int temp = number;

        // Compute sum of digits
        while (temp != 0) {
            sum += temp % 10;
            temp /= 10;
        }

        // Output
        System.out.println("The sum of the digits is: " + sum);

        sc.close();
    }
}

    

