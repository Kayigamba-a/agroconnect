package agroconnect.view;

import agroconnect.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class BuyerDashboardView extends JFrame {
    private JTable listingsTable;
    private JTable jobsTable;
    private JButton logoutButton;
    private JButton refreshButton;
    private JButton reportButton;
    private JTextField reportReasonField;

    public BuyerDashboardView(User user) {
        setTitle("Buyer Dashboard - " + user.getFullName());
        setSize(1100, 700);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Welcome, " + user.getFullName() + " (BUYER)"));
        logoutButton = new JButton("Logout");
        refreshButton = new JButton("Refresh");
        top.add(logoutButton);
        top.add(refreshButton);

        top.add(new JLabel("Report reason:"));
        reportReasonField = new JTextField(20);
        top.add(reportReasonField);
        reportButton = new JButton("Report Farmer");
        top.add(reportButton);

        listingsTable = new JTable(new DefaultTableModel(new String[]{"ID", "Seller", "Category", "Crop", "Qty", "Unit", "Price"}, 0));
        jobsTable = new JTable(new DefaultTableModel(new String[]{"Job ID", "Poster ID", "Service Type", "Description", "Budget", "Status"}, 0));

        JSplitPane splitPane = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
                new JScrollPane(listingsTable), new JScrollPane(jobsTable));
        splitPane.setDividerLocation(350);

        add(top, BorderLayout.NORTH);
        add(splitPane, BorderLayout.CENTER);
    }

    public JTable getListingsTable() { return listingsTable; }
    public JTable getJobsTable() { return jobsTable; }
    public JButton getLogoutButton() { return logoutButton; }
    public JButton getRefreshButton() { return refreshButton; }
    public JButton getReportButton() { return reportButton; }
    public JTextField getReportReasonField() { return reportReasonField; }
}
