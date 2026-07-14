package agroconnect.view;

import agroconnect.model.User;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class FarmerDashboardView extends JFrame {
    private JComboBox<String> categoryCombo;
    private JTextField cropNameField;
    private JTextField quantityField;
    private JComboBox<String> unitCombo;
    private JTextField priceField;
    private JButton logoutButton, addListingButton, refreshListingsButton, submitGovRequestButton;
    private JTable listingsTable;
    private JTable jobsTable;
    private JComboBox<String> jobStatusCombo;
    private JButton updateJobStatusButton;
    private JComboBox<String> supplyTypeCombo;
    private JTextField requestDetailsField, quantityNeededField;
    private JComboBox<String> serviceTypeCombo;
    private JTextArea jobDescriptionArea;
    private JTextField jobBudgetField;
    private JButton postJobButton;

    public FarmerDashboardView(User user) {
        setTitle("Farmer Dashboard - " + user.getFullName());
        setSize(1100, 750);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());

        JPanel top = new JPanel(new FlowLayout(FlowLayout.LEFT));
        top.add(new JLabel("Welcome, " + user.getFullName() + " (FARMER)"));
        logoutButton = new JButton("Logout");
        top.add(logoutButton);
        add(top, BorderLayout.NORTH);

        JPanel form = new JPanel(new GridLayout(0, 2, 8, 8));
        form.setBorder(BorderFactory.createTitledBorder("Post Crop Listing"));
        categoryCombo = new JComboBox<>();
        cropNameField = new JTextField();
        quantityField = new JTextField();
        unitCombo = new JComboBox<>();
        priceField = new JTextField();
        addListingButton = new JButton("Add Listing");
        refreshListingsButton = new JButton("Refresh Listings");

        form.add(new JLabel("<html>Category <font color='red'>*</font></html>")); form.add(categoryCombo);
        form.add(new JLabel("<html>Crop Name <font color='red'>*</font></html>")); form.add(cropNameField);
        form.add(new JLabel("<html>Quantity <font color='red'>*</font></html>")); form.add(quantityField);
        form.add(new JLabel("<html>Unit <font color='red'>*</font></html>")); form.add(unitCombo);
        form.add(new JLabel("<html>Price per Unit <font color='red'>*</font></html>")); form.add(priceField);
        form.add(addListingButton); form.add(refreshListingsButton);

        JPanel govPanel = new JPanel(new GridLayout(0, 2, 8, 8));
        govPanel.setBorder(BorderFactory.createTitledBorder("Government Supply Request"));
        supplyTypeCombo = new JComboBox<>(new String[]{"SEEDS", "MANURE"});
        requestDetailsField = new JTextField();
        quantityNeededField = new JTextField();
        submitGovRequestButton = new JButton("Submit Request");
        govPanel.add(new JLabel("Supply Type")); govPanel.add(supplyTypeCombo);
        govPanel.add(new JLabel("Details")); govPanel.add(requestDetailsField);
        govPanel.add(new JLabel("Quantity Needed")); govPanel.add(quantityNeededField);
        govPanel.add(submitGovRequestButton); govPanel.add(new JLabel(""));

        JPanel jobPanel = new JPanel(new GridLayout(0, 2, 8, 8));
        jobPanel.setBorder(BorderFactory.createTitledBorder("Post Agri Job"));
        serviceTypeCombo = new JComboBox<>(new String[]{"TRANSPORT", "LABOR", "MACHINERY", "SUPPLIES"});
        jobDescriptionArea = new JTextArea(2, 20);
        jobBudgetField = new JTextField();
        postJobButton = new JButton("Post Job");
        jobPanel.add(new JLabel("<html>Service Type <font color='red'>*</font></html>")); jobPanel.add(serviceTypeCombo);
        jobPanel.add(new JLabel("<html>Description <font color='red'>*</font></html>")); jobPanel.add(new JScrollPane(jobDescriptionArea));
        jobPanel.add(new JLabel("<html>Budget <font color='red'>*</font></html>")); jobPanel.add(jobBudgetField);
        jobPanel.add(postJobButton); jobPanel.add(new JLabel(""));

        JPanel controlPanel = new JPanel(new BorderLayout());
        controlPanel.add(top, BorderLayout.NORTH);

        JPanel panelsRow = new JPanel(new GridLayout(1, 3, 8, 8));
        panelsRow.add(form);
        panelsRow.add(govPanel);
        panelsRow.add(jobPanel);
        controlPanel.add(panelsRow, BorderLayout.CENTER);

        listingsTable = new JTable(new DefaultTableModel(new String[]{"ID", "Seller", "Category", "Crop", "Qty", "Unit", "Price"}, 0));
        listingsTable.setFillsViewportHeight(true);

        jobsTable = new JTable(new DefaultTableModel(new String[]{"Job ID", "Poster ID", "Service Type", "Description", "Budget", "Status"}, 0));
        jobsTable.setFillsViewportHeight(true);
        jobStatusCombo = new JComboBox<>();
        updateJobStatusButton = new JButton("Update Job Status");

        JPanel jobsControl = new JPanel(new FlowLayout(FlowLayout.LEFT));
        jobsControl.add(new JLabel("Change status:"));
        jobsControl.add(jobStatusCombo);
        jobsControl.add(updateJobStatusButton);

        JPanel jobsPanel = new JPanel(new BorderLayout());
        jobsPanel.setBorder(BorderFactory.createTitledBorder("My Jobs"));
        jobsPanel.add(jobsControl, BorderLayout.NORTH);
        jobsPanel.add(new JScrollPane(jobsTable), BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.VERTICAL_SPLIT,
            new JScrollPane(listingsTable), jobsPanel);
        split.setDividerLocation(240);
        split.setResizeWeight(0.5);
        split.setOneTouchExpandable(true);

        add(controlPanel, BorderLayout.NORTH);
        add(split, BorderLayout.CENTER);
    }

    public JComboBox<String> getCategoryCombo() { return categoryCombo; }
    public JTextField getCropNameField() { return cropNameField; }
    public JTextField getQuantityField() { return quantityField; }
    public JComboBox<String> getUnitCombo() { return unitCombo; }
    public JTextField getPriceField() { return priceField; }
    public JButton getLogoutButton() { return logoutButton; }
    public JButton getAddListingButton() { return addListingButton; }
    public JButton getRefreshListingsButton() { return refreshListingsButton; }
    public JTable getListingsTable() { return listingsTable; }
    public JComboBox<String> getSupplyTypeCombo() { return supplyTypeCombo; }
    public JTextField getRequestDetailsField() { return requestDetailsField; }
    public JTextField getQuantityNeededField() { return quantityNeededField; }
    public JButton getSubmitGovRequestButton() { return submitGovRequestButton; }
    public JComboBox<String> getServiceTypeCombo() { return serviceTypeCombo; }
    public JTextArea getJobDescriptionArea() { return jobDescriptionArea; }
    public JTextField getJobBudgetField() { return jobBudgetField; }
    public JButton getPostJobButton() { return postJobButton; }
    public JTable getJobsTable() { return jobsTable; }
    public JComboBox<String> getJobStatusCombo() { return jobStatusCombo; }
    public JButton getUpdateJobStatusButton() { return updateJobStatusButton; }
    
    public void setCategoryOptions(java.util.List<String> categories) {
        categoryCombo.removeAllItems();
        for (String category : categories) {
            categoryCombo.addItem(category);
        }
    }
    
    public void setUnitOptions(java.util.List<String> units) {
        unitCombo.removeAllItems();
        for (String unit : units) {
            unitCombo.addItem(unit);
        }
    }

    public void setJobStatusOptions(java.util.List<String> statuses) {
        jobStatusCombo.removeAllItems();
        for (String s : statuses) jobStatusCombo.addItem(s);
    }
}
