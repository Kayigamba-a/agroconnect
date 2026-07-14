package agroconnect.controller;

import agroconnect.dao.AgriJobDAO;
import agroconnect.dao.CropListingDAO;
import agroconnect.dao.ReportDisputeDAO;
import agroconnect.dao.UserDAO;
import agroconnect.model.AgriJob;
import agroconnect.model.CropListing;
import agroconnect.model.User;
import agroconnect.view.BuyerDashboardView;
import agroconnect.view.LoginView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class BuyerController {
    private final BuyerDashboardView view;
    private final User user;
    private final CropListingDAO cropDAO = new CropListingDAO();
    private final AgriJobDAO jobDAO = new AgriJobDAO();
    private final ReportDisputeDAO reportDAO = new ReportDisputeDAO();
    private final UserDAO userDAO = new UserDAO();

    public BuyerController(BuyerDashboardView view, User user) {
        this.view = view;
        this.user = user;
        loadData();
        this.view.getRefreshButton().addActionListener(e -> loadData());
        this.view.getLogoutButton().addActionListener(e -> logout());
        this.view.getReportButton().addActionListener(e -> reportFarmer());
    }

    private void reportFarmer() {
        int row = view.getListingsTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Select a listing to report.");
            return;
        }

        String reason = view.getReportReasonField().getText().trim();
        if (reason.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Enter a reason for the report.");
            return;
        }

        int sellerId = Integer.parseInt(view.getListingsTable().getValueAt(row, 1).toString());
        if (reportDAO.createReport(user.getUserId(), sellerId, reason)) {
            JOptionPane.showMessageDialog(view, "Report submitted successfully.");
            view.getReportReasonField().setText("");
        } else {
            JOptionPane.showMessageDialog(view, "Could not submit report. Please try again.");
        }
    }

    private void logout() {
        view.dispose();
        LoginView loginView = new LoginView();
        new LoginController(loginView, userDAO);
        loginView.setVisible(true);
    }

    private void loadData() {
        loadListings();
        loadJobs();
    }

    private void loadListings() {
        DefaultTableModel model = (DefaultTableModel) view.getListingsTable().getModel();
        model.setRowCount(0);
        List<CropListing> listings = cropDAO.getAllListings();
        for (CropListing c : listings) {
            model.addRow(new Object[]{c.getListingId(), c.getSellerId(), c.getCategoryName(), c.getCropName(), c.getQuantity(), c.getUnitType(), c.getPricePerUnit()});
        }
    }

    private void loadJobs() {
        DefaultTableModel model = (DefaultTableModel) view.getJobsTable().getModel();
        model.setRowCount(0);
        List<AgriJob> jobs = jobDAO.getAllJobs();
        for (AgriJob j : jobs) {
            model.addRow(new Object[]{j.getJobId(), j.getPosterId(), j.getServiceType(), j.getDescription(), j.getBudget(), j.getStatus()});
        }
    }
}
