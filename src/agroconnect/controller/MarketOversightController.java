package agroconnect.controller;

import agroconnect.dao.AgriJobDAO;
import agroconnect.dao.CropListingDAO;
import agroconnect.dao.MarketDataDAO;
import agroconnect.dao.UserDAO;
import agroconnect.model.AgriJob;
import agroconnect.model.CropListing;
import agroconnect.util.FlaggedPriceCellRenderer;
import agroconnect.view.LoginView;
import agroconnect.view.MarketOversightDashboardView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class MarketOversightController {
    private final MarketOversightDashboardView view;
    private final CropListingDAO cropDAO = new CropListingDAO();
    private final MarketDataDAO marketDataDAO = new MarketDataDAO();
    private final UserDAO userDAO = new UserDAO();
    private final AgriJobDAO jobDAO = new AgriJobDAO();

    public MarketOversightController(MarketOversightDashboardView view) {
        this.view = view;
        loadData();
        this.view.getRefreshButton().addActionListener(e -> loadData());
        this.view.getDeleteListingButton().addActionListener(e -> deleteSelectedListing());
        this.view.getLogoutButton().addActionListener(e -> logout());
    }

    private void logout() {
        view.dispose();
        LoginView loginView = new LoginView();
        new LoginController(loginView, userDAO);
        loginView.setVisible(true);
    }

    private void loadData() {
        DefaultTableModel listingsModel = (DefaultTableModel) view.getListingsTable().getModel();
        listingsModel.setRowCount(0);
        List<CropListing> listings = cropDAO.getAllListings();
        for (CropListing c : listings) {
            listingsModel.addRow(new Object[]{c.getListingId(), c.getSellerId(), c.getCategoryName(), c.getCropName(), c.getQuantity(), c.getUnitType(), c.getPricePerUnit()});
        }

        view.getPriceTrendsTable().setModel(marketDataDAO.getPriceTrendsTableModel());
        
        // Apply color renderer for flagged prices
        for (int i = 0; i < view.getPriceTrendsTable().getColumnCount(); i++) {
            view.getPriceTrendsTable().getColumnModel().getColumn(i).setCellRenderer(new FlaggedPriceCellRenderer());
        }
        
        loadJobs();
    }

    private void deleteSelectedListing() {
        int row = view.getListingsTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Select a listing first.");
            return;
        }
        int listingId = Integer.parseInt(view.getListingsTable().getValueAt(row, 0).toString());
        if (cropDAO.deleteListing(listingId)) {
            JOptionPane.showMessageDialog(view, "Listing deleted.");
            loadData();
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
