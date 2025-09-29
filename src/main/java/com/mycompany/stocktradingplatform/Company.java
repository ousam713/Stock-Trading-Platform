/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stocktradingplatform;

import javax.swing.JButton;

/**
 *
 * @author ousam713
 */


public class Company 
{
    private static double budget = 20000;
    private static double totalInvestement = 0;
    private static double availableCash = 20000;
    
    private String name;
    private double currentSharePrice;
    private double rebaseSharePrice; // price when the customer buys shares
    private int numberOfShares = 1000000;
    private int boughtShares = 0;
    private double upDownPrice;
    private double invested = 0;
    private boolean isInvested = false;
    
    private JButton buyBtn;
    private JButton sellBtn;
    
    // Constructor
    public Company(String name, double initialSharePrice) 
    {
        this.name = name;
        this.currentSharePrice = initialSharePrice;
        this.rebaseSharePrice = initialSharePrice;
    }
    
    // GETTERS AND SETTERS (Your existing ones)
    
    public static double getAvailableCash()
    {
        double s = 0;
        for(Company c: StockTradingPlatform.companies)
        {
            s += c.getInvested();
        }
        Company.availableCash = Company.budget - s;
        return Company.budget - s;
    }
    
    public static double getTotalInvestement() 
    {
        double s = 0;
        for(Company c: StockTradingPlatform.companies)
        {
            s += c.getInvested();
        }
        Company.totalInvestement = s;
        return s;
    }
    
    public static double getBudget() 
    {
        return Company.budget;
    }
    
    public static void setBudget(double b) 
    {
        Company.budget = b;
    }
    
    public double getInvested() 
    {
        return this.invested;
    }
    
    public void setInvested(double i) 
    {
        this.invested = i;
        this.isInvested = (i > 0);
    }
    
    public boolean getIsInvested() 
    {
        return this.isInvested;
    }
    
    public String getName() 
    {
        return name;
    }
    
    public void setName(String name) 
    {
        this.name = name;
    }
    
    public double getCurrentSharePrice() 
    {
        return currentSharePrice;
    }
    
    public void setCurrentSharePrice(double currentChange) 
    {
        this.currentSharePrice = currentChange * this.currentSharePrice + this.currentSharePrice;
    }
    
    public double getRebaseSharePrice() 
    {
        return rebaseSharePrice;
    }
    
    public void setRebaseSharePrice(double rebaseSharePrice) 
    {
        this.rebaseSharePrice = rebaseSharePrice;
    }
    
    public int getNumberOfShares() 
    {
        return numberOfShares;
    }
    
    public void setNumberOfShares(int numberOfShares) 
    {
        this.numberOfShares = numberOfShares;
    }
    
    public int getBoughtShares() {
        return boughtShares;
    }
    
    public void setBoughtShares(int boughtShares) {
        this.boughtShares = boughtShares;
    }
    
    public double getUpDownPrice() 
    {
        return upDownPrice;
    }
    
    public void setUpDownPrice(double upDownPrice) 
    {
        this.upDownPrice = upDownPrice;
    }    
    
    public JButton getBuyBtn() 
    {
        return buyBtn;
    }
    
    public void setBuyBtn(JButton btn) {
        this.buyBtn = btn;
    }
    
    public JButton getSellBtn() 
    {
        return sellBtn;
    }
    
    public void setSellBtn(JButton btn) {
        this.sellBtn = btn;
    }
    
    // BUSINESS LOGIC METHODS
    
    /**
     * Buy shares of this company
     * @param shares Number of shares to buy
     * @return true if purchase successful, false otherwise
     */
    public boolean buyShares(int shares) {
        double cost = shares * currentSharePrice;
        double availableCash = Company.getAvailableCash();
        
        if (cost > availableCash) {
            return false; // Insufficient funds
        }
        
        if (shares > numberOfShares) {
            return false; // Not enough shares available
        }
        
        // If this is the first purchase, set rebase price
        if (boughtShares == 0) {
            rebaseSharePrice = currentSharePrice;
        } else {
            // Calculate weighted average for rebase price
            double totalCost = invested + cost;
            int totalShares = boughtShares + shares;
            rebaseSharePrice = totalCost / totalShares;
        }
        
        // Update values
        boughtShares += shares;
        numberOfShares -= shares;
        invested += cost;
        isInvested = true;
        
        // Enable sell button if it exists
        if (sellBtn != null) {
            sellBtn.setEnabled(true);
        }
        
        return true;
    }
    
    /**
     * Sell shares of this company
     * @param shares Number of shares to sell
     * @return true if sale successful, false otherwise
     */
    public boolean sellShares(int shares) {
        if (shares > boughtShares) {
            return false; // Don't own enough shares
        }
        
        double revenue = shares * currentSharePrice;
        double costBasis = shares * rebaseSharePrice;
        
        // Update values
        boughtShares -= shares;
        numberOfShares += shares;
        invested -= costBasis;
        
        // If all shares sold, reset investment status
        if (boughtShares == 0) {
            isInvested = false;
            invested = 0;
            rebaseSharePrice = currentSharePrice;
            
            // Disable sell button if it exists
            if (sellBtn != null) {
                sellBtn.setEnabled(false);
            }
        }
        
        return true;
    }
    
    /**
     * Calculate current profit or loss on this investment
     * @return Profit (positive) or Loss (negative) in currency
     */
    public double getProfitLoss() {
        if (boughtShares > 0) {
            double currentValue = boughtShares * currentSharePrice;
            return currentValue - invested;
        }
        return 0;
    }
    
    /**
     * Calculate profit/loss as a percentage
     * @return Percentage profit (positive) or loss (negative)
     */
    public double getProfitLossPercentage() {
        if (invested > 0) {
            return (getProfitLoss() / invested) * 100;
        }
        return 0;
    }
    
    /**
     * Get current market value of owned shares
     * @return Current value of all owned shares
     */
    public double getCurrentValue() {
        return boughtShares * currentSharePrice;
    }
    
    @Override
    public String toString() {
        return String.format("%s - Price: %.2f dh - Owned: %d shares - Invested: %.2f dh", 
            name, currentSharePrice, boughtShares, invested);
    }
}