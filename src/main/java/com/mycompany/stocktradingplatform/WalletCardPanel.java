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
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JLabel;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTable;
import javax.swing.table.DefaultTableCellRenderer;
import javax.swing.table.DefaultTableModel;

/**
 *
 * @author ousam713
 */

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import javax.swing.table.DefaultTableCellRenderer;
import java.awt.*;

public class WalletCardPanel extends javax.swing.JPanel 
{
    
    private JLabel balanceLabel;
    private JLabel cashLabel;
    private JLabel investedLabel;
    private DefaultTableModel tableModel;
    private Timer refreshTimer;
    
    public WalletCardPanel(CardLayout cardLayout, JPanel cardPanel) 
    {
        setLayout(new BorderLayout());
        Color backColor = new Color(0xfcfcfc);
        setBackground(backColor);
        
        // Title at the top
        JLabel titleLabel = new JLabel("My Wallet", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(backColor);
        add(titleLabel, BorderLayout.NORTH);
        
        // Main content panel
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(backColor);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Summary panel (Balance, Available Cash, Total Investment)
        JPanel summaryPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        summaryPanel.setBackground(backColor);
        summaryPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        summaryPanel.add(new JLabel("Balance:"));
        balanceLabel = new JLabel(String.format("%.2f dh", Company.getBudget()));
        balanceLabel.setFont(new Font("Arial", Font.BOLD, 14));
        summaryPanel.add(balanceLabel);
        
        summaryPanel.add(new JLabel("Available Cash:"));
        cashLabel = new JLabel(String.format("%.2f dh", Company.getAvailableCash()));
        cashLabel.setFont(new Font("Arial", Font.BOLD, 14));
        summaryPanel.add(cashLabel);
        
        summaryPanel.add(new JLabel("Total Invested:"));
        investedLabel = new JLabel(String.format("%.2f dh", Company.getTotalInvestement()));
        investedLabel.setFont(new Font("Arial", Font.BOLD, 14));
        summaryPanel.add(investedLabel);
        
        contentPanel.add(summaryPanel, BorderLayout.NORTH);
        
        // JTable for investments
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(backColor);
        
        // Create column names
        String[] columnNames = {"Company", "Shares", "Invested", "Current Value", "Profit/Loss"};
        
        // Create table model
        tableModel = new DefaultTableModel(columnNames, 0) 
        {
            @Override
            public boolean isCellEditable(int row, int column) 
            {
                return false;
            }
        };
        
        // Populate table with data
        refreshTableData();
        
        // Create the table
        JTable investmentTable = new JTable(tableModel);
        investmentTable.setFillsViewportHeight(true);
        investmentTable.setRowHeight(25);
        investmentTable.setFont(new Font("Arial", Font.PLAIN, 12));
        investmentTable.setSelectionBackground(new Color(255, 235, 59));
        investmentTable.setBackground(Color.WHITE);
        
        // Customize header
        investmentTable.getTableHeader().setFont(new Font("Arial", Font.BOLD, 13));
        investmentTable.getTableHeader().setBackground(new Color(255, 193, 7));
        investmentTable.getTableHeader().setForeground(Color.BLACK);
        investmentTable.getTableHeader().setReorderingAllowed(false);
        
        // Center align numeric columns
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        for (int i = 1; i < 5; i++) 
        {
            investmentTable.getColumnModel().getColumn(i).setCellRenderer(centerRenderer);
        }
        
        // Color code profit/loss column
        DefaultTableCellRenderer profitLossRenderer = new DefaultTableCellRenderer() 
        {
            @Override
            public Component getTableCellRendererComponent(JTable table, Object value,
                    boolean isSelected, boolean hasFocus, int row, int column) 
            {
                Component c = super.getTableCellRendererComponent(table, value, isSelected, hasFocus, row, column);
                
                String text = value.toString();
                if (text.contains("+")) 
                {
                    c.setForeground(new Color(0, 150, 0)); // Green for profit
                    setFont(getFont().deriveFont(Font.BOLD));
                } else if (text.contains("-") && !text.equals("0.00 dh")) 
                {
                    c.setForeground(new Color(200, 0, 0)); // Red for loss
                    setFont(getFont().deriveFont(Font.BOLD));
                } else 
                {
                    c.setForeground(Color.BLACK);
                    setFont(getFont().deriveFont(Font.PLAIN));
                }
                setHorizontalAlignment(JLabel.CENTER);
                return c;
            }
        };
        investmentTable.getColumnModel().getColumn(4).setCellRenderer(profitLossRenderer);
        
        // Add table to scroll pane
        JScrollPane scrollPane = new JScrollPane(investmentTable);
        scrollPane.setPreferredSize(new Dimension(650, 200));
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY, 1), 
            "Investment Portfolio"
        ));
        
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        contentPanel.add(tablePanel, BorderLayout.CENTER);
        
        add(contentPanel, BorderLayout.CENTER);
        
        // Button panel at the bottom
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(backColor);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JButton returnButton = new JButton("← Back to Main Menu");
        returnButton.addActionListener(e -> 
        {
            stopAutoRefresh();
            cardLayout.show(cardPanel, "Main manu");
        });
        buttonPanel.add(returnButton);
        
        add(buttonPanel, BorderLayout.SOUTH);
        
        // Start auto-refresh timer (updates every 2 seconds)
        startAutoRefresh();
    }
    
    /**
     * Start automatic refresh of wallet data
     */
    private void startAutoRefresh() 
    {
        refreshTimer = new Timer(2000, e -> refreshData());
        refreshTimer.start();
    }
    
    /**
     * Stop automatic refresh
     */
    private void stopAutoRefresh() 
    {
        if (refreshTimer != null) 
        {
            refreshTimer.stop();
        }
    }
    
    /**
     * Refresh all data
     */
    private void refreshData() 
    {
        // Update summary labels
        balanceLabel.setText(String.format("%.2f dh", Company.getBudget()));
        cashLabel.setText(String.format("%.2f dh", Company.getAvailableCash()));
        investedLabel.setText(String.format("%.2f dh", Company.getTotalInvestement()));
        
        // Refresh table
        refreshTableData();
    }
    
    /**
     * Refresh table data
     */
    private void refreshTableData() 
    {
        tableModel.setRowCount(0); // Clear existing data
        
        int n = StockTradingPlatform.companies.size();
        for(int i = 0; i < n; i++) 
        {
            Company company = StockTradingPlatform.companies.get(i);
            
            // Only show companies with investments
            if (company.getBoughtShares() > 0) 
            {
                double currentValue = company.getCurrentValue();
                double profitLoss = company.getProfitLoss();
                String plString = profitLoss >= 0 ? 
                    String.format("+%.2f dh", profitLoss) : 
                    String.format("%.2f dh", profitLoss);
                
                Object[] rowData = 
                {
                    company.getName(),
                    company.getBoughtShares() + " shares",
                    String.format("%.2f dh", company.getInvested()),
                    String.format("%.2f dh", currentValue),
                    plString
                };
                tableModel.addRow(rowData);
            }
        }
        
        // If no investments, show a message
        if (tableModel.getRowCount() == 0) 
        {
            Object[] emptyRow = {"No investments yet", "-", "-", "-", "-"};
            tableModel.addRow(emptyRow);
        }
    }
    
    /**
     * Static factory method for compatibility
     */
    public static JPanel getWalletCardPanel(CardLayout cardLayout, JPanel cardPanel) 
    {
        return new WalletCardPanel(cardLayout, cardPanel);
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
