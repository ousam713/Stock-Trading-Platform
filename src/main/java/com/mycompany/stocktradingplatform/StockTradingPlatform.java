package com.mycompany.stocktradingplatform;

import java.util.ArrayList;

/**
 *
 * @author ousam713
 */

public class StockTradingPlatform 
{

    public static ArrayList<Company> companies = new ArrayList<>();
    
    public static void addCompany(Company company) 
    {
        companies.add(company);
    }
    
    public static void main(String[] args) 
    {
        HalperFunctions.create2Companies();
        java.awt.EventQueue.invokeLater(() -> new MainJFrame());
    }
}
