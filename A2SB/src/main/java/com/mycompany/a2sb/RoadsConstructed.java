/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.a2sb;

/**
 *
 * @author Alister Dhunraj
 */
public abstract class RoadsConstructed implements RoadsInterface {
    
    protected String city;
    protected int totalRoads;

    public RoadsConstructed(String city, int totalRoads) {
        this.city = city;
        this.totalRoads = totalRoads;
    }

    @Override
    public String getCity() {
        return city;
    }

    @Override
    public int getTotalRoads() {
        return totalRoads;
    }
}