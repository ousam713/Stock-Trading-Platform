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
    
    public static void create3Companies()
    {
        StockTradingPlatform.addCompany(new Company("Apple", 150.0, 1000, 5.0));
        StockTradingPlatform.addCompany(new Company("Google", 2800.0, 500, 25.0));
    }
}
