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
    private String name;
    private double currentSharePrice;
    private double rebaseSharePrice; // price when the coustmor buy shares
    private int numberOfShares;
    private double upDownPrice;
    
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

    public void setCurrentSharePrice(double currentSharePrice) 
    {
        this.currentSharePrice = currentSharePrice;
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
    
    
    public Company(String name, double currentSharePrice, double rebaseSharePrice, int numberOfShares, double upDownPrice) 
    {
        this.name = name;
        this.currentSharePrice = currentSharePrice;
        this.rebaseSharePrice = rebaseSharePrice;
        this.numberOfShares = numberOfShares;
        this.upDownPrice = upDownPrice;
    }
}
