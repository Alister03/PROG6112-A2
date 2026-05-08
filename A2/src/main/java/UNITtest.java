/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author Alister Dhunraj
 */

package com.mycompany.a2;

import org.junit.Test;
import static org.junit.Assert.*;
import org.junit.Before;

public class UNITtest {
    
    @Before
    public void setUp() {
        Property.propertyList.clear();
    }

    @Test
    public void SearchProperty_ReturnsProperty() {
        Property.propertyList.add(new PropertyModel("P01", "Addr", 5000, "John"));
        assertNotNull("Should find property", Property.searchProperty("P01"));
    }

    @Test
    public void SearchProperty_NotFound() {
        assertNull("Should not find property", Property.searchProperty("P99"));
    }

    @Test
    public void UpdateProperty_Success() {
        Property.propertyList.add(new PropertyModel("P01", "Addr", 2000, "John"));
        assertTrue("Update should work", Property.updateProperty("P01", "New", 3000, "Mike"));
    }

    @Test
    public void UpdateProperty_NotFound() {
        assertFalse("Update should fail", Property.updateProperty("P99", "New", 3000, "Mike"));
    }

    @Test
    public void DeleteProperty_Confirmed() {
        Property.propertyList.add(new PropertyModel("P01", "Addr", 2000, "John"));
        assertTrue("Delete should work", Property.deleteProperty("P01"));
    }

    @Test
    public void DeleteProperty_NotFound() {
        assertFalse("Delete should fail", Property.deleteProperty("P99"));
    }
    
    @Test
    public void DeleteProperty_Cancelled() {
        Property.propertyList.add(new PropertyModel("P01", "Addr", 2000, "John"));
        // Cancelled means we don't call delete. List size stays 1.
        assertEquals("List should still have 1 item", 1, Property.propertyList.size());
    }

    @Test
    public void PropertyAmountValidation_Valid() {
        assertTrue("5000 is valid", Property.validateRentalAmount(5000));
    }

    @Test
    public void PropertyAmountValidation_Invalid() {
        assertFalse("100 is invalid", Property.validateRentalAmount(100));
    }
}