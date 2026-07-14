package agroconnect.controller;

//import agroconnect.dao.AgriJobDAO;
import agroconnect.dao.CropListingDAO;
import agroconnect.dao.GovSupplyRequestDAO;
import agroconnect.dao.MarketDataDAO;
import agroconnect.dao.UserDAO;
//import agroconnect.model.AgriJob;
import agroconnect.model.CropListing;
import agroconnect.model.GovSupplyRequest;
import agroconnect.util.FlaggedPriceCellRenderer;
import agroconnect.view.GovernmentDashboardView;
import agroconnect.view.LoginView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class GovernmentController {
    private final GovernmentDashboardView view;
    private final GovSupplyRequestDAO govDAO = new GovSupplyRequestDAO();
    private final MarketDataDAO marketDataDAO = new MarketDataDAO();
    private final CropListingDAO cropDAO = new CropListingDAO();
    private final UserDAO userDAO = new UserDAO();
    //private final AgriJobDAO jobDAO = new AgriJobDAO();

    public GovernmentController(GovernmentDashboardView view) {
        this.view = view;
        loadData();
        this.view.getRefreshButton().addActionListener(e -> loadData());
        this.view.getUpdateStatusButton().addActionListener(e -> updateRequestStatus());
        this.view.getLogoutButton().addActionListener(e -> logout());
    }

    private void logout() {
        view.dispose();
        LoginView loginView = new LoginView();
        new LoginController(loginView, userDAO);
        loginView.setVisible(true);
    }

    private void updateRequestStatus() {
        int row = view.getRequestsTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Select a request first.");
            return;
        }
        String newStatus = (String) view.getStatusCombo().getSelectedItem();
        int requestId = Integer.parseInt(view.getRequestsTable().getValueAt(row, 0).toString());
        if (govDAO.updateRequestStatus(requestId, newStatus)) {
            JOptionPane.showMessageDialog(view, "Request updated to " + newStatus);
            loadData();
        } else {
            JOptionPane.showMessageDialog(view, "Could not update request status.");
        }
    }

    private void loadData() {
        DefaultTableModel model = (DefaultTableModel) view.getRequestsTable().getModel();
        model.setRowCount(0);
        List<GovSupplyRequest> requests = govDAO.getAllRequests();
        for (GovSupplyRequest r : requests) {
            model.addRow(new Object[]{r.getRequestId(), r.getFarmerId(), r.getSupplyType(), r.getDetails(), r.getQuantityNeeded(), r.getRequestStatus()});
        }
        view.getPriceTrendsTable().setModel(marketDataDAO.getPriceTrendsTableModel());
        
        // Apply color renderer for flagged prices
        for (int i = 0; i < view.getPriceTrendsTable().getColumnCount(); i++) {
            view.getPriceTrendsTable().getColumnModel().getColumn(i).setCellRenderer(new FlaggedPriceCellRenderer());
        }
        
        loadListings();
    }
    
    private void loadListings() {
        DefaultTableModel model = (DefaultTableModel) view.getListingsTable().getModel();
        model.setRowCount(0);
        List<CropListing> listings = cropDAO.getAllListings();
        for (CropListing c : listings) {
            model.addRow(new Object[]{c.getListingId(), c.getSellerId(), c.getCategoryName(), c.getCropName(), c.getQuantity(), c.getUnitType(), c.getPricePerUnit()});
        }
    }
}
