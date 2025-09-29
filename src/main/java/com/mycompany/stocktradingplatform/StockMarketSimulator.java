/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stocktradingplatform;

/**
 *
 * @author ousam713
 */

import javax.swing.*;
import java.awt.*;
import java.util.Random;

public class StockMarketSimulator 
{
    
    private static Timer simulationTimer;
    private static boolean isRunning = false;
    private static Random random = new Random();
    
    /**
     * Start the market simulation
     * Updates stock prices every 2 seconds
     */
    public static void startSimulation() 
    {
        if (isRunning) 
        {
            return;
        }
        
        isRunning = true;
        
        
        simulationTimer = new Timer(2000, e -> 
        {
            updateMarketPrices();
        });
        
        simulationTimer.start();
        System.out.println("Market simulation started!");
    }
    
    /**
     * Stop the market simulation
     */
    public static void stopSimulation() 
    {
        if (simulationTimer != null) {
            simulationTimer.stop();
            isRunning = false;
            System.out.println("Market simulation stopped!");
        }
    }
    
    
    public static boolean isSimulationRunning() 
    {
        return isRunning;
    }
    
    /**
     * Update all company stock prices
     * This runs on the Event Dispatch Thread (EDT) so UI updates are safe
     */
    private static void updateMarketPrices() 
    {
        int n = StockTradingPlatform.companies.size();
        
        for (int i = 0; i < n; i++) {
            Company company = StockTradingPlatform.companies.get(i);
            
            double priceChangePercent = (random.nextDouble() * 4.0) - 2.0;
            
            company.setUpDownPrice(priceChangePercent);
            
            
            company.setCurrentSharePrice(priceChangePercent / 100.0);
            
            
            updateButtonStates(company);
        }
        
        
        System.out.println("Market updated at: " + new java.util.Date());
    }
    
    /**
     * Update button states based on ownership
     */
    private static void updateButtonStates(Company company) 
    {
        if (company.getSellBtn() != null) {
            company.getSellBtn().setEnabled(company.getBoughtShares() > 0);
        }
    }
    
    /**
     * Set simulation speed (in ms)
     */
    public static void setSimulationSpeed(int milliseconds) 
    {
        if (simulationTimer != null) {
            simulationTimer.setDelay(milliseconds);
        }
    }
}