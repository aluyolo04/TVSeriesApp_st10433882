/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tvseriesapp_st10433882.tests;

import com.mycompany.tvseriesapp_st10433882.Series;
import com.mycompany.tvseriesapp_st10433882.SeriesModel;
import org.junit.Before;
import org.junit.Test;

import java.util.ArrayList;

import static org.junit.Assert.*;

public class SeriesTest {

    @Before
    public void setUp() {
        // Reset before each test
        Series.seriesList = new ArrayList<>();
        Series.seriesList.add(new SeriesModel("101", "Extreme Sports", "12", "10"));
    }

    @Test
    public void TestSearchSeries() {
        SeriesModel found = Series.findSeriesById("101");
        assertNotNull(found);
        assertEquals("Extreme Sports", found.SeriesName);
    }

    @Test
    public void TestSearchSeries_SeriesNotFound() {
        SeriesModel found = Series.findSeriesById("999");
        assertNull(found);
    }

    @Test
    public void TestSeriesAgeRestriction_AgeValid() {
        assertTrue(Series.isValidAge("12"));
    }

    @Test
    public void TestSeriesAgeRestriction_AgeInvalid() {
        assertFalse(Series.isValidAge("25"));
        assertFalse(Series.isValidAge("abc"));
    }
}
