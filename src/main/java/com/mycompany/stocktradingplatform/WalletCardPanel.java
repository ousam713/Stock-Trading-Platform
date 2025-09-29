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

public class WalletCardPanel extends javax.swing.JPanel {
    
    public static JPanel getWalletCardPanel(CardLayout cardLayout, JPanel cardPanel) {
        JPanel walletPanel = new JPanel(new BorderLayout());
        Color backColor = new Color(0x84acce);
        walletPanel.setBackground(backColor);
        
        // Title at the top
        JLabel titleLabel = new JLabel("My Wallet", JLabel.CENTER);
        titleLabel.setFont(new Font("Arial", Font.BOLD, 24));
        titleLabel.setBorder(BorderFactory.createEmptyBorder(10, 0, 10, 0));
        titleLabel.setOpaque(true);
        titleLabel.setBackground(backColor);
        walletPanel.add(titleLabel, BorderLayout.NORTH);
        
        // Main content panel
        JPanel contentPanel = new JPanel(new BorderLayout());
        contentPanel.setBackground(backColor);
        contentPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        // Summary panel (Balance, Available Cash, Total Investment)
        JPanel summaryPanel = new JPanel(new GridLayout(3, 2, 10, 10));
        summaryPanel.setBackground(backColor);
        summaryPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 20, 0));
        
        summaryPanel.add(new JLabel("Balance:"));
        summaryPanel.add(new JLabel(Company.getBudget() + " dh"));
        summaryPanel.add(new JLabel("Available Cash:"));
        summaryPanel.add(new JLabel(Company.getAvailableCash() + " dh"));
        summaryPanel.add(new JLabel("Total Invested:"));
        summaryPanel.add(new JLabel(Company.getTotalInvestement() + " dh"));
        
        contentPanel.add(summaryPanel, BorderLayout.NORTH);
        
        // JTable for investments
        JPanel tablePanel = new JPanel(new BorderLayout());
        tablePanel.setBackground(backColor);
        
        // Create column names
        String[] columnNames = {"Invested in", "Amount"};
        
        // Create table model
        DefaultTableModel tableModel = new DefaultTableModel(columnNames, 0) {
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make all cells non-editable
            }
        };
        
        // Populate table with data
        int n = StockTradingPlatform.companies.size();
        for(int i = 0; i < n; i++) {
            Object[] rowData = {
                StockTradingPlatform.companies.get(i).getName(),
                StockTradingPlatform.companies.get(i).getInvested() + " dh"
            };
            tableModel.addRow(rowData);
        }
        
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
        
        // Center align the "Amount" column
        DefaultTableCellRenderer centerRenderer = new DefaultTableCellRenderer();
        centerRenderer.setHorizontalAlignment(JLabel.CENTER);
        investmentTable.getColumnModel().getColumn(1).setCellRenderer(centerRenderer);
        
        // Add table to scroll pane
        JScrollPane scrollPane = new JScrollPane(investmentTable);
        scrollPane.setPreferredSize(new Dimension(500, 200));
        scrollPane.setBorder(BorderFactory.createTitledBorder(
            BorderFactory.createLineBorder(Color.GRAY, 1), 
            "Investment Details"
        ));
        
        tablePanel.add(scrollPane, BorderLayout.CENTER);
        contentPanel.add(tablePanel, BorderLayout.CENTER);
        
        walletPanel.add(contentPanel, BorderLayout.CENTER);
        
        // Return button panel at the bottom
        JPanel buttonPanel = new JPanel(new FlowLayout(FlowLayout.LEFT));
        buttonPanel.setBackground(backColor);
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(10, 20, 10, 20));
        
        JButton returnButton = new JButton("← Back to Main Menu");
        returnButton.setFont(new Font("Arial", Font.PLAIN, 12));
        returnButton.addActionListener(e -> {
            cardLayout.show(cardPanel, "Main manu");
        });
        
        buttonPanel.add(returnButton);
        walletPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        return walletPanel;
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
