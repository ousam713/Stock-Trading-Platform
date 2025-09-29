/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.stocktradingplatform;

import java.awt.Image;
import javax.swing.ImageIcon;

/**
 *
 * @author ousam713
 */
public class HalperFunctions 
{
    public static ImageIcon getResizedIcon(String path) 
	{
		try 
		{
			Image originalIcon= new ImageIcon(path)
                                                .getImage()
                                                .getScaledInstance(130, 110, Image.SCALE_SMOOTH);
			ImageIcon resizedIcon = new ImageIcon(originalIcon);
			
			return resizedIcon;
		} catch(Exception e) 
		{
			System.out.println("unable to lorad images");
			return null;
		}
	}
    
    public static void create2Companies()
    {
        StockTradingPlatform.addCompany(new Company("Samsung", 150.0, 1000));
        StockTradingPlatform.addCompany(new Company("Tesla", 2800.0, 500));
    }
}
