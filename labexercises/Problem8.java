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
public class Problem8 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Input
        System.out.print("Input the radius of the circle: ");
        double radius = sc.nextDouble();

        // Calculations
        double perimeter = 2 * Math.PI * radius;
        double area = Math.PI * radius * radius;

        // Output
        System.out.println("Perimeter is = " + perimeter);
        System.out.println("Area is = " + area);

        sc.close();
    }
}

    

