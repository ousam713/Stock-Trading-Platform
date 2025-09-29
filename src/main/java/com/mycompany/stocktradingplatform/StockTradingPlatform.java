package com.mycompany.stocktradingplatform;

import java.util.ArrayList;

/**
 *
 * @author ousam713
 */

public class StockTradingPlatform 
{

    private static ArrayList<Company> companies = new ArrayList<>();
    
    public static void addCompany(Company company) 
    {
        companies.add(company);
    }
    
    public static void main(String[] args) 
    {
        
        
        
        java.awt.EventQueue.invokeLater(() -> new MainJFrame());
    }
}
