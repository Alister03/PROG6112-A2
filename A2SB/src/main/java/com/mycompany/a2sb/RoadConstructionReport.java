/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.a2sb;

/**
 *
 * @author Alister Dhunraj
 */
public class RoadConstructionReport extends RoadsConstructed {

    public RoadConstructionReport(String city, int totalRoads) {
        super(city, totalRoads);
    }

    public void printReport() {
        System.out.println("ROAD CONSTRUCTION REPORT");
        System.out.println("~~~~~~~~~~~~~~~~~~~~~~~~~~~~~~");
        System.out.println("CITY: " + getCity());
        System.out.println("NUMBER OF ROADS: " + getTotalRoads());
    }
}