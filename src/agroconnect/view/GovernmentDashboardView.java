package agroconnect.view;

import agroconnect.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class GovernmentDashboardView extends JFrame {
    private JTable requestsTable;
    private JTable priceTrendsTable;
    private JTable listingsTable;
    private JButton logoutButton;
    private JButton refreshButton;
    private JComboBox<String> statusCombo;
    private JButton updateStatusButton;

    public GovernmentDashboardView(User user) {
        setTitle("Government Dashboard - " + user.getFullName());
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Welcome, " + user.getFullName() + " (GOVERNMENT)"));
        logoutButton = new JButton("Logout");
        refreshButton = new JButton("Refresh");
        statusCombo = new JComboBox<>(new String[]{"SUBMITTED", "IN_REVIEW", "APPROVED", "REJECTED"});
        updateStatusButton = new JButton("Update Request Status");
        top.add(logoutButton);
        top.add(refreshButton);
        top.add(new JLabel("Status:"));
        top.add(statusCombo);
        top.add(updateStatusButton);

        requestsTable = new JTable(new DefaultTableModel(new String[]{"ID", "Farmer", "Type", "Details", "Quantity", "Status"}, 0));
        priceTrendsTable = new JTable(new DefaultTableModel(new String[]{"ID", "Category", "Average Price", "Flagged", "Flag Reason", "Updated At"}, 0));
        listingsTable = new JTable(new DefaultTableModel(new String[]{"ID", "Seller", "Category", "Crop", "Qty", "Unit", "Price"}, 0));

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                new JScrollPane(requestsTable), new JScrollPane(priceTrendsTable));
        splitPane.setDividerLocation(250);

        add(top, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
        add(new JScrollPane(listingsTable), BorderLayout.SOUTH);
    }

    public JTable getRequestsTable() { return requestsTable; }
    public JTable getPriceTrendsTable() { return priceTrendsTable; }
    public JTable getListingsTable() { return listingsTable; }
    public JButton getLogoutButton() { return logoutButton; }
    public JButton getRefreshButton() { return refreshButton; }
    public JComboBox<String> getStatusCombo() { return statusCombo; }
    public JButton getUpdateStatusButton() { return updateStatusButton; }
}
