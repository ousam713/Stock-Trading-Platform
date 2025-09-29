/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/GUIForms/JPanel.java to edit this template
 */
package com.mycompany.stocktradingplatform;

import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;
import java.util.HashMap;
import java.util.Map;

public class MarketCardPanel extends javax.swing.JPanel 
{
    
    private Map<Company, JLabel> priceLabelMap;
    private Map<Company, JLabel> changeLabelMap;
    private Timer refreshTimer;
    
    public MarketCardPanel(CardLayout cardLayout, JPanel cardPanel) 
    {
        setLayout(new BorderLayout());
        Color backColor = new Color(0xf5f5f5);
        setBackground(backColor);
        
        priceLabelMap = new HashMap<>();
        changeLabelMap = new HashMap<>();
        
        // Title at the top
        JLabel titleLabel = new JLabel("Stock Market", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        add(titleLabel, BorderLayout.NORTH);
        
        // Main content panel with scroll
        JPanel contentPanel = new JPanel();
        contentPanel.setLayout(new BoxLayout(contentPanel, BoxLayout.Y_AXIS));
        contentPanel.setBackground(backColor);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Create a row for each company
        int n = StockTradingPlatform.companies.size();
        for(int i = 0; i < n; i++) 
        {
            Company company = StockTradingPlatform.companies.get(i);
            contentPanel.add(createCompanyRow(company));
        }
        
        // Add content to scroll pane
        JScrollPane scrollPane = new JScrollPane(contentPanel);
        scrollPane.setBorder(BorderFactory.createEmptyBorder());
        scrollPane.getVerticalScrollBar().setUnitIncrement(16);
        add(scrollPane, BorderLayout.CENTER);
        
        // Bottom panel with controls
        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.setBackground(backColor);
        
        // Simulation controls
        JPanel controlPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        controlPanel.setBackground(backColor);
        controlPanel.setBorder(BorderFactory.createEmptyBorder(5, 20, 5, 20));
        
        JButton startSimBtn = new JButton("▶ Start Market");
        startSimBtn.setBackground(new Color(76, 175, 80));
        startSimBtn.setForeground(Color.WHITE);
        startSimBtn.setFocusPainted(false);
        
        JButton stopSimBtn = new JButton("⏸ Pause Market");
        stopSimBtn.setBackground(new Color(255, 152, 0));
        stopSimBtn.setForeground(Color.WHITE);
        stopSimBtn.setFocusPainted(false);
        stopSimBtn.setEnabled(false);
        
        startSimBtn.addActionListener(e -> 
        {
            StockMarketSimulator.startSimulation();
            startSimBtn.setEnabled(false);
            stopSimBtn.setEnabled(true);
        });
        
        stopSimBtn.addActionListener(e -> 
        {
            StockMarketSimulator.stopSimulation();
            startSimBtn.setEnabled(true);
            stopSimBtn.setEnabled(false);
        });
        
        controlPanel.add(startSimBtn);
        controlPanel.add(stopSimBtn);
        
        bottomPanel.add(controlPanel, BorderLayout.CENTER);
        
        // Return button
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(backColor);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 20, 10, 20));
        
        JButton returnButton = new JButton("← Back to Main Menu");
        returnButton.setFont(new Font("Arial", Font.PLAIN, 12));
        returnButton.addActionListener(e -> 
        {
            stopAutoRefresh();
            cardLayout.show(cardPanel, "Main manu");
        });
        
        buttonPanel.add(returnButton);
        bottomPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        add(bottomPanel, BorderLayout.SOUTH);
        
        // Start auto-refresh for price labels
        startAutoRefresh();
    }
    
    private JPanel createCompanyRow(Company company) 
    {
        JPanel companyPanel = new JPanel(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        companyPanel.setMaximumSize(new Dimension(Integer.MAX_VALUE, 60));
        companyPanel.setBorder(BorderFactory.createCompoundBorder(
            BorderFactory.createEmptyBorder(5, 0, 5, 0),
            BorderFactory.createLineBorder(Color.GRAY, 1)
        ));
        companyPanel.setBackground(Color.WHITE);
        
        gbc.fill = GridBagConstraints.BOTH;
        gbc.insets = new Insets(5, 10, 5, 10);
        gbc.weightx = 0.3;
        
        // Company name
        gbc.gridx = 0;
        JLabel nameLabel = new JLabel(company.getName());
        nameLabel.setFont(new Font("Arial", Font.BOLD, 14));
        companyPanel.add(nameLabel, gbc);
        
        // Price info panel
        gbc.gridx = 1;
        gbc.weightx = 0.3;
        JPanel pricePanel = new JPanel(new GridLayout(2, 1, 0, 2));
        pricePanel.setBackground(Color.WHITE);
        
        JLabel priceLabel = new JLabel(String.format("%.2f dh", company.getCurrentSharePrice()));
        priceLabel.setFont(new Font("Arial", Font.BOLD, 16));
        pricePanel.add(priceLabel);
        priceLabelMap.put(company, priceLabel);
        
        JLabel changeLabel = new JLabel("0.00%");
        changeLabel.setFont(new Font("Arial", Font.PLAIN, 11));
        changeLabel.setForeground(Color.GRAY);
        pricePanel.add(changeLabel);
        changeLabelMap.put(company, changeLabel);
        
        companyPanel.add(pricePanel, gbc);
        
        // Buy button
        gbc.gridx = 2;
        gbc.weightx = 0.2;
        JButton buyBtn = new JButton("Buy");
        buyBtn.setBackground(new Color(76, 175, 80));
        buyBtn.setForeground(Color.WHITE);
        buyBtn.setFocusPainted(false);
        buyBtn.setFont(new Font("Arial", Font.BOLD, 12));
        company.setBuyBtn(buyBtn);
        
        buyBtn.addActionListener(e -> handleBuy(company));
        companyPanel.add(buyBtn, gbc);
        
        // Sell button
        gbc.gridx = 3;
        gbc.weightx = 0.2;
        JButton sellBtn = new JButton("Sell");
        sellBtn.setBackground(new Color(244, 67, 54));
        sellBtn.setForeground(Color.WHITE);
        sellBtn.setFocusPainted(false);
        sellBtn.setFont(new Font("Arial", Font.BOLD, 12));
        company.setSellBtn(sellBtn);
        
        sellBtn.setEnabled(company.getBoughtShares() > 0);
        
        sellBtn.addActionListener(e -> handleSell(company));
        companyPanel.add(sellBtn, gbc);
        
        return companyPanel;
    }
    
    private void startAutoRefresh() 
    {
        refreshTimer = new Timer(2000, e -> updatePriceLabels());
        refreshTimer.start();
    }
    
    private void stopAutoRefresh() 
    {
        if (refreshTimer != null) 
        {
            refreshTimer.stop();
        }
    }
    
    private void updatePriceLabels() {
        for (Map.Entry<Company, JLabel> entry : priceLabelMap.entrySet()) 
        {
            Company company = entry.getKey();
            JLabel priceLabel = entry.getValue();
            JLabel changeLabel = changeLabelMap.get(company);
            
            // Update price
            priceLabel.setText(String.format("%.2f dh", company.getCurrentSharePrice()));
            
            // Update change percentage with color
            double changePercent = company.getUpDownPrice();
            String changeText = String.format("%+.2f%%", changePercent);
            changeLabel.setText(changeText);
            
            if (changePercent > 0) 
            {
                changeLabel.setForeground(new Color(0, 150, 0)); // Green
            } else if (changePercent < 0) 
            {
                changeLabel.setForeground(new Color(200, 0, 0)); // Red
            } else 
            {
                changeLabel.setForeground(Color.GRAY);
            }
            
            // Update sell button state
            if (company.getSellBtn() != null) 
            {
                company.getSellBtn().setEnabled(company.getBoughtShares() > 0);
            }
        }
    }
    
    private void handleBuy(Company company) {
        double availableCash = Company.getAvailableCash();
        
        String input = JOptionPane.showInputDialog(
            this,
            "How many shares do you want to buy?\n" + 
            "Current price: " + String.format("%.2f dh", company.getCurrentSharePrice()) + "\n" +
            "Available shares: " + company.getNumberOfShares() + "\n" +
            "Available cash: " + String.format("%.2f dh", availableCash),
            "Buy Shares - " + company.getName(),
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (input != null && !input.trim().isEmpty()) 
        {
            try 
            {
                int sharesToBuy = Integer.parseInt(input.trim());
                double totalCost = sharesToBuy * company.getCurrentSharePrice();
                
                if (sharesToBuy <= 0) 
                {
                    JOptionPane.showMessageDialog(this, 
                        "Please enter a positive number!", 
                        "Invalid Input", 
                        JOptionPane.ERROR_MESSAGE);
                } else if (sharesToBuy > company.getNumberOfShares()) 
                {
                    JOptionPane.showMessageDialog(this, 
                        "Not enough shares available!\nAvailable: " + company.getNumberOfShares() + " shares", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                } else if (totalCost > availableCash) 
                {
                    JOptionPane.showMessageDialog(this, 
                        "Insufficient funds!\n" + 
                        "You need: " + String.format("%.2f dh", totalCost) + "\n" +
                        "You have: " + String.format("%.2f dh", availableCash), 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                } else 
                {
                    boolean success = company.buyShares(sharesToBuy);
                    
                    if (success) 
                    {
                        JOptionPane.showMessageDialog(this, 
                            "Successfully bought " + sharesToBuy + " shares for " + 
                            String.format("%.2f dh", totalCost) + "\n" +
                            "Remaining cash: " + String.format("%.2f dh", Company.getAvailableCash()), 
                            "Success", 
                            JOptionPane.INFORMATION_MESSAGE);
                        updatePriceLabels();
                    }
                }
            } catch (NumberFormatException ex) 
            {
                JOptionPane.showMessageDialog(this, 
                    "Please enter a valid number!", 
                    "Invalid Input", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    private void handleSell(Company company) 
    {
        if (company.getBoughtShares() == 0) 
        {
            JOptionPane.showMessageDialog(this, 
                "You don't own any shares of this company!", 
                "Error", 
                JOptionPane.ERROR_MESSAGE);
            return;
        }
        
        double profitLoss = company.getProfitLoss();
        double profitLossPercentage = company.getProfitLossPercentage();
        String plStatus = profitLoss >= 0 ? "Profit" : "Loss";
        
        String input = JOptionPane.showInputDialog(
            this,
            "How many shares do you want to sell?\n" + 
            "Current price: " + String.format("%.2f dh", company.getCurrentSharePrice()) + "\n" +
            "You own: " + company.getBoughtShares() + " shares\n" +
            "Purchase price: " + String.format("%.2f dh", company.getRebaseSharePrice()) + "\n" +
            plStatus + ": " + String.format("%.2f dh (%.2f%%)", Math.abs(profitLoss), profitLossPercentage),
            "Sell Shares - " + company.getName(),
            JOptionPane.QUESTION_MESSAGE
        );
        
        if (input != null && !input.trim().isEmpty()) 
        {
            try {
                int sharesToSell = Integer.parseInt(input.trim());
                
                if (sharesToSell <= 0) 
                {
                    JOptionPane.showMessageDialog(this, 
                        "Please enter a positive number!", 
                        "Invalid Input", 
                        JOptionPane.ERROR_MESSAGE);
                } else if (sharesToSell > company.getBoughtShares()) 
                {
                    JOptionPane.showMessageDialog(this, 
                        "You don't own that many shares!\nYou own: " + 
                        company.getBoughtShares() + " shares", 
                        "Error", 
                        JOptionPane.ERROR_MESSAGE);
                } else 
                {
                    double totalRevenue = sharesToSell * company.getCurrentSharePrice();
                    double costBasis = sharesToSell * company.getRebaseSharePrice();
                    double saleProfit = totalRevenue - costBasis;
                    
                    boolean success = company.sellShares(sharesToSell);
                    
                    if (success) {
                        String profitMessage = saleProfit >= 0 ? 
                            "Profit: " + String.format("%.2f dh", saleProfit) :
                            "Loss: " + String.format("%.2f dh", Math.abs(saleProfit));
                        
                        JOptionPane.showMessageDialog(this, 
                            "Successfully sold " + sharesToSell + " shares for " + 
                            String.format("%.2f dh", totalRevenue) + "\n" +
                            profitMessage + "\n" +
                            "Available cash: " + String.format("%.2f dh", Company.getAvailableCash()), 
                            "Success", 
                            JOptionPane.INFORMATION_MESSAGE);
                        updatePriceLabels();
                    }
                }
            } catch (NumberFormatException ex) 
            {
                JOptionPane.showMessageDialog(this, 
                    "Please enter a valid number!", 
                    "Invalid Input", 
                    JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    public static JPanel getMarketCardPanel(CardLayout cardLayout, JPanel cardPanel) {
        return new MarketCardPanel(cardLayout, cardPanel);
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
