package agroconnect.view;

import agroconnect.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class AdminDashboardView extends JFrame {
    private JTable pendingUsersTable;
    private JTable allUsersTable;
    private JTable reportsTable;
    private JButton logoutButton;
    private JButton refreshButton;
    private JButton approveButton;
    private JButton suspendButton;
    private JButton setPendingButton;
    private JButton addUserButton;

    private JTextField fullNameField;
    private JTextField phoneField;
    private JPasswordField passwordField;
    private JComboBox<String> roleCombo;
    private JComboBox<String> statusCombo;
    private JTextField locationField;

    public AdminDashboardView(User user) {
        setTitle("Admin Dashboard - " + user.getFullName());
        setSize(1100, 720);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        JPanel top = new JPanel(new BorderLayout());
        JPanel toolbar = new JPanel(new FlowLayout(FlowLayout.LEFT));
        toolbar.add(new JLabel("Welcome, " + user.getFullName() + " (ADMIN)"));
        logoutButton = new JButton("Logout");
        refreshButton = new JButton("Refresh");
        approveButton = new JButton("Approve Selected User");
        suspendButton = new JButton("Suspend Selected User");
        setPendingButton = new JButton("Set Selected User Pending");
        toolbar.add(logoutButton);
        toolbar.add(refreshButton);
        toolbar.add(approveButton);
        toolbar.add(suspendButton);
        toolbar.add(setPendingButton);
        top.add(toolbar, BorderLayout.NORTH);

        JPanel addUserPanel = new JPanel(new GridBagLayout());
        addUserPanel.setBorder(BorderFactory.createTitledBorder("Add New User"));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(5, 5, 5, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        fullNameField = new JTextField(18);
        phoneField = new JTextField(12);
        passwordField = new JPasswordField(12);
        roleCombo = new JComboBox<>(new String[]{"ADMIN", "FARMER", "BUYER", "MARKET_OVERSIGHT", "GOVERNMENT"});
        statusCombo = new JComboBox<>(new String[]{"APPROVED", "PENDING", "SUSPENDED"});
        locationField = new JTextField(12);
        addUserButton = new JButton("Add User");

        int y = 0;
        gbc.gridx = 0; gbc.gridy = y; addUserPanel.add(new JLabel("<html>Full Name <font color='red'>*</font></html>"), gbc);
        gbc.gridx = 1; addUserPanel.add(fullNameField, gbc);
        gbc.gridx = 2; addUserPanel.add(new JLabel("<html>Phone <font color='red'>*</font></html>"), gbc);
        gbc.gridx = 3; addUserPanel.add(phoneField, gbc);
        y++;
        gbc.gridx = 0; gbc.gridy = y; addUserPanel.add(new JLabel("<html>Password <font color='red'>*</font></html>"), gbc);
        gbc.gridx = 1; addUserPanel.add(passwordField, gbc);
        gbc.gridx = 2; addUserPanel.add(new JLabel("<html>Role <font color='red'>*</font></html>"), gbc);
        gbc.gridx = 3; addUserPanel.add(roleCombo, gbc);
        y++;
        gbc.gridx = 0; gbc.gridy = y; addUserPanel.add(new JLabel("<html>Status <font color='red'>*</font></html>"), gbc);
        gbc.gridx = 1; addUserPanel.add(statusCombo, gbc);
        gbc.gridx = 2; addUserPanel.add(new JLabel("Location:"), gbc);
        gbc.gridx = 3; addUserPanel.add(locationField, gbc);
        gbc.gridx = 3; gbc.gridy = y + 1; addUserPanel.add(addUserButton, gbc);

        top.add(addUserPanel, BorderLayout.CENTER);
        add(top, BorderLayout.NORTH);

        pendingUsersTable = new JTable(new DefaultTableModel(new String[]{"ID", "Name", "Phone", "Role", "Status", "Location"}, 0));
        allUsersTable = new JTable(new DefaultTableModel(new String[]{"ID", "Name", "Phone", "Role", "Status", "Location"}, 0));
        reportsTable = new JTable(new DefaultTableModel(new String[]{"ID", "Reporter", "Reported User", "Reason", "Action", "Status", "Reported At"}, 0));

        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 8, 8));
        centerPanel.add(wrap("Pending Users", pendingUsersTable));
        centerPanel.add(wrap("All Users", allUsersTable));
        centerPanel.add(wrap("Reports and Disputes", reportsTable));

        add(centerPanel, BorderLayout.CENTER);
    }

    private JPanel wrap(String title, JTable table) {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setBorder(BorderFactory.createTitledBorder(title));
        panel.add(new JScrollPane(table), BorderLayout.CENTER);
        return panel;
    }

    public JTable getPendingUsersTable() { return pendingUsersTable; }
    public JTable getAllUsersTable() { return allUsersTable; }
    public JTable getReportsTable() { return reportsTable; }
    public JButton getRefreshButton() { return refreshButton; }
    public JButton getApproveButton() { return approveButton; }
    public JButton getSuspendButton() { return suspendButton; }
    public JButton getSetPendingButton() { return setPendingButton; }
    public JButton getAddUserButton() { return addUserButton; }
    public JTextField getFullNameField() { return fullNameField; }
    public JTextField getPhoneField() { return phoneField; }
    public JPasswordField getPasswordField() { return passwordField; }
    public JComboBox<String> getRoleCombo() { return roleCombo; }
    public JComboBox<String> getStatusCombo() { return statusCombo; }
    public JTextField getLocationField() { return locationField; }
    public JButton getLogoutButton() { return logoutButton; }
}
