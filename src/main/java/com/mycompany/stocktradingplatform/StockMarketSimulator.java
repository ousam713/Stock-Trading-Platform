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
            return; // Already running
        }
        
        isRunning = true;
        
        // Create a timer that fires every 2000 milliseconds (2 seconds)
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
    
    /**
     * Check if simulation is running
     */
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
            
            // Generate random price change between -2% and +2%
            double priceChangePercent = (random.nextDouble() * 4.0) - 2.0; // -2.0 to +2.0
            
            // Store the price change in the company
            company.setUpDownPrice(priceChangePercent);
            
            // Update the current share price using your existing setter
            // Note: Your setter multiplies by current price and adds it
            // So we need to pass the percentage as decimal (2% = 0.02)
            company.setCurrentSharePrice(priceChangePercent / 100.0);
            
            // Update button states if company has buttons
            updateButtonStates(company);
        }
        
        // Notify listeners that data has changed
        notifyDataChanged();
        
        // Debug output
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
     * Notify all panels that data has changed
     * This is where you can trigger UI updates
     */
    private static void notifyDataChanged() 
    {
        // Trigger events or use observer pattern here
        // For now, we'll just repaint any registered panels
        SwingUtilities.invokeLater(() -> 
        {
            // You can add listeners here to update specific panels
            // Example: walletPanel.refreshData();
        });
    }
    
    /**
     * Set simulation speed (in milliseconds)
     */
    public static void setSimulationSpeed(int milliseconds) 
    {
        if (simulationTimer != null) {
            simulationTimer.setDelay(milliseconds);
        }
    }
}