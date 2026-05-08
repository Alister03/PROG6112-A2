/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.a2sb;
import java.util.Scanner;

/**
 *
 * @author Alister Dhunraj
 */
public class RunApplication {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter the city: ");
        String cityInput = scanner.nextLine();

        System.out.print("Enter total number of roads: ");
        int roadsInput = scanner.nextInt();

        RoadConstructionReport report = new RoadConstructionReport(cityInput, roadsInput);
        report.printReport();
        
        scanner.close();
    }
}