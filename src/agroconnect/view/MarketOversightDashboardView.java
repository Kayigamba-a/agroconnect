package agroconnect.view;

import agroconnect.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class MarketOversightDashboardView extends JFrame {
    private JTable listingsTable;
    private JTable priceTrendsTable;
    private JButton logoutButton;
    private JButton refreshButton;
    private JButton deleteListingButton;
    private JTable jobsTable;

    public MarketOversightDashboardView(User user) {
        setTitle("Market Oversight Dashboard - " + user.getFullName());
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Welcome, " + user.getFullName() + " (MARKET OVERSIGHT)"));
        logoutButton = new JButton("Logout");
        refreshButton = new JButton("Refresh");
        deleteListingButton = new JButton("Delete Selected Listing");
        top.add(logoutButton);
        top.add(refreshButton);
        top.add(deleteListingButton);

        listingsTable = new JTable(new DefaultTableModel(new String[]{"ID", "Seller", "Category", "Crop", "Qty", "Unit", "Price"}, 0));
        priceTrendsTable = new JTable(new DefaultTableModel(new String[]{"ID", "Category", "Average Price", "Flagged", "Flag Reason", "Updated At"}, 0));
        jobsTable = new JTable(new DefaultTableModel(new String[]{"Job ID", "Poster ID", "Service Type", "Description", "Budget", "Status"}, 0));

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                new JScrollPane(listingsTable), new JScrollPane(priceTrendsTable));
        splitPane.setDividerLocation(300);

        add(top, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
        add(new JScrollPane(jobsTable), BorderLayout.SOUTH);
    }

    public JTable getListingsTable() { return listingsTable; }
    public JTable getPriceTrendsTable() { return priceTrendsTable; }
    public JTable getJobsTable() { return jobsTable; }
    public JButton getLogoutButton() { return logoutButton; }
    public JButton getRefreshButton() { return refreshButton; }
    public JButton getDeleteListingButton() { return deleteListingButton; }
}
