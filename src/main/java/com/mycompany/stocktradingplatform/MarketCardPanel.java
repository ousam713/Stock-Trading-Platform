/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.stocktradingplatform;

import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.GridLayout;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import javax.swing.BorderFactory;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;

/**
 *
 * @author ousam713
 */
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MarketCardPanel extends javax.swing.JPanel {
    
    public static JPanel getMarketCardPanel(CardLayout cardLayout, JPanel cardPanel) {
        JPanel marketPanel = new JPanel(new BorderLayout());
        marketPanel.setBackground(new Color(0xf5f5f5));
        
        // Title at the top
        JLabel titleLabel = new JLabel("Stock Market", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        marketPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Main content panel with scroll
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(new Color(0xf5f5f5));
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Create a row for each company
        int n = StockTradingPlatform.companies.size();
        for(int i = 0; i < n; i++) {
            Company company = StockTradingPlatform.companies.get(i);
            
            // Create a panel for this company
            JPanel companyPanel = new JPanel(new GridLayout(1, 4, 10, 0));
            companyPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 50));
            companyPanel.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(5, 0, 5, 0),
                BorderFactory.createLineBorder(Color.GRAY, 1)
            ));
            companyPanel.setBackground(Color.WHITE);
            
            // Company name
            JLabel nameLabel = new JLabel(company.getName(), JLabel.CENTER);
            nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
            companyPanel.add(nameLabel);
            
            // Share price
            JLabel priceLabel = new JLabel(String.format("%.2f dh", company.getCurrentSharePrice()), JLabel.CENTER);
            priceLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            companyPanel.add(priceLabel);
            
            // Buy button
            JButton buyBtn = new JButton("Buy");
            buyBtn.setBackground(new Color(76, 175, 80));
            buyBtn.setForeground(Color.WHITE);
            buyBtn.setFocusPainted(false);
            buyBtn.setFont(new Font("Arial", Font.BOLD, 12));
            
            // Store reference in company (if needed)
            company.setBuyBtn(buyBtn);
            
            buyBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    handleBuy(company, priceLabel);
                }
            });
            companyPanel.add(buyBtn);
            
            // Sell button
            JButton sellBtn = new JButton("Sell");
            sellBtn.setBackground(new Color(244, 67, 54));
            sellBtn.setForeground(Color.WHITE);
            sellBtn.setFocusPainted(false);
            sellBtn.setFont(new Font("Arial", Font.BOLD, 12));
            
            // Store reference in company (if needed)
            company.setSellBtn(sellBtn);
            
            // Initially disable sell button if no shares owned
            if (company.getBoughtShares() == 0) {
                sellBtn.setEnabled(false);
            }
            
            sellBtn.addActionListener(new ActionListener() {
                @Override
                public void actionPerformed(ActionEvent e) {
                    handleSell(company, priceLabel);
                }
            });
            companyPanel.add(sellBtn);
            
            contentPanel.add(companyPanel);
        }
        
        // Add content to scroll pane
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        marketPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Return button panel at the bottom
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(new Color(0xf5f5f5));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JButton returnButton = new JButton("← Back to Main Menu");
//        returnButton.setFont(new Font("Arial", Font.PLAIN, 12));
        returnButton.addActionListener(e -> {
            cardLayout.show(cardPanel, "Main manu");
        });
        
        buttonPanel.add(returnButton);
        marketPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return marketPanel;
    }
    
    // Handle buy action
    private static void handleBuy(Company company, JLabel priceLabel) {
        double availableCash = Company.getAvailableCash();
        
        // Show dialog to ask how many shares to buy
        String input = JOptionPane.showInputDialog(
            null,
            "How many shares do you want to buy?\n" + 
            "Current price: " + String.format("%.2f dh", company.getCurrentSharePrice()) + "\n" +
            "Available shares: " + company.getNumberOfShares() + "\n" +
            "Available cash: " + String.format("%.2f dh", availableCash),
            "Buy Shares - " + company.getName(),
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (input != null && !input.trim().isEmpty()) {
            try {
                int sharesToBuy = Integer.parseInt(input.trim());
                double totalCost = sharesToBuy * company.getCurrentSharePrice();
                
                if (sharesToBuy <= 0) {
                    JOptionPane.showMessageDialog(null, 
                        "Please enter a positive number!", 
                        "Invalid Input", 
                        JOptionPane.ERROR_MESSAGE);
                } else if (sharesToBuy > company.getNumberOfShares()) {
                    JOptionPane.showMessageDialog(null, 
                        "Not enough shares available!\nAvailable: " + company.getNumberOfShares() + " shares", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                } else if (totalCost > availableCash) {
                    JOptionPane.showMessageDialog(null, 
                        "Insufficient funds!\n" + 
                        "You need: " + String.format("%.2f dh", totalCost) + "\n" +
                        "You have: " + String.format("%.2f dh", availableCash), 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                } else {
                    // Execute the purchase
                    boolean success = company.buyShares(sharesToBuy);
                    
                    if (success) {
                        JOptionPane.showMessageDialog(null, 
                            "Successfully bought " + sharesToBuy + " shares for " + 
                            String.format("%.2f dh", totalCost) + "\n" +
                            "Remaining cash: " + String.format("%.2f dh", Company.getAvailableCash()), 
                            "Success", 
                            JOptionPane.INFORMATION_MESSAGE);
                        
                        // Update the price label if needed
                        priceLabel.setText(String.format("%.2f dh", company.getCurrentSharePrice()));
                    } else {
                        JOptionPane.showMessageDialog(null, 
                            "Purchase failed! Please try again.", 
                            "Error", 
                            JOptionPane.ERROR_MESSAGE);
                    }
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, 
                    "Please enter a valid number!", 
                    "Invalid Input", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // Handle sell action
    private static void handleSell(Company company, JLabel priceLabel) {
        if (company.getBoughtShares() == 0) {
            JOptionPane.showMessageDialog(null, "You don't own any shares of this company!", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        // Show dialog to ask how many shares to sell
        String input = JOptionPane.showInputDialog(
            null,
            "How many shares do you want to sell?\nCurrent price: " + 
            String.format("%.2f dh", company.getCurrentSharePrice()) +
            "\nYou own: " + company.getBoughtShares() + " shares",
            "Sell Shares",
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (input != null && !input.trim().isEmpty()) {
            try {
                int sharesToSell = Integer.parseInt(input.trim());
                
                if (sharesToSell <= 0) {
                    JOptionPane.showMessageDialog(null, "Please enter a positive number!", "Invalid Input", JOptionPane.ERROR_MESSAGE);
                } else if (sharesToSell > company.getBoughtShares()) {
                    JOptionPane.showMessageDialog(null, "You don't own that many shares!\nYou own: " + 
                        company.getBoughtShares() + " shares", "Error", JOptionPane.ERROR_MESSAGE);
                } else {
                    // Execute the sale
                    double totalRevenue = sharesToSell * company.getCurrentSharePrice();
                    company.sellShares(sharesToSell);
                    JOptionPane.showMessageDialog(null, 
                        "Successfully sold " + sharesToSell + " shares for " + 
                        String.format("%.2f dh", totalRevenue), 
                        "Success", JOptionPane.INFORMATION_MESSAGE);
                    
                    // Update the price label if needed
                    priceLabel.setText(String.format("%.2f dh", company.getCurrentSharePrice()));
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(null, "Please enter a valid number!", "Invalid Input", JOptionPane.ERROR_MESSAGE);
            }
        }
    }

    /**
     * This method is called from within the constructor to initialize the form.
     * WARNING: Do NOT modify this code. The content of this method is always
     * regenerated by the Form Editor.
     */
    @SuppressWarnings("unchecked")
    // <editor-fold defaultstate="collapsed" desc="Generated Code">//GEN-BEGIN:initComponents
    private void initComponents() {

        javax.swing.GroupLayout layout = new javax.swing.GroupLayout(this);
        this.setLayout(layout);
        layout.setHorizontalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 400, Short.MAX_VALUE)
        );
        layout.setVerticalGroup(
            layout.createParallelGroup(javax.swing.GroupLayout.Alignment.LEADING)
            .addGap(0, 300, Short.MAX_VALUE)
        );
    }// </editor-fold>//GEN-END:initComponents


    // Variables declaration - do not modify//GEN-BEGIN:variables
    // End of variables declaration//GEN-END:variables
}
