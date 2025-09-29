/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stocktradingplatform;

/**
 *
 * @author ousam713
 */
public class Company 
{
    private static double budget = 20000;
    private static double totalInvestement = 0;
    private static double availableCash = 0;
    
    
    private String name;
    private double currentSharePrice ;
    private double rebaseSharePrice; // price when the coustmor buy shares
    private int numberOfShares = 1000000;
    private int boughtShares = 0;
    private double upDownPrice;
    private double invested = 0;
    private boolean isInvested = false;
    
    public int getBoughtShares()
    {
        return boughtShares;
    }
    
    public static double getAvailableCash()
    {
        double s = 0;
        for(Company c: StockTradingPlatform.companies)
        {
            s += c.getInvested();
        }
        Company.availableCash = Company.budget-s;
        return Company.budget-s;
    }
    
//    public static void setAvailableCash()
//    {
//        
//    }
    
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

//    public static void setTotalInvestement(double i) 
//    {
//        Company.totalInvestement = i;
//    }
    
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
        this.isInvested = true;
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
        this.currentSharePrice = currentChange*this.currentSharePrice + this.currentSharePrice;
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

    
    public double getUpDownPrice() 
    {
        return upDownPrice;
    }

    public void setUpDownPrice(double upDownPrice) 
    {
        this.upDownPrice = upDownPrice;
    }    
    
    
    public Company(String name, double currentSharePrice, int numberOfShares)
    {
        this.name = name;
        this.currentSharePrice = currentSharePrice;
        this.numberOfShares = numberOfShares;
    }
}
