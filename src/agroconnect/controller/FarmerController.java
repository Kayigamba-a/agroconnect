package agroconnect.controller;

import agroconnect.dao.AgriJobDAO;
import agroconnect.dao.CropListingDAO;
import agroconnect.dao.GovSupplyRequestDAO;
import agroconnect.dao.UserDAO;
import agroconnect.model.AgriJob;
import agroconnect.model.CropListing;
import agroconnect.model.GovSupplyRequest;
import agroconnect.model.User;
import agroconnect.view.FarmerDashboardView;
import agroconnect.view.LoginView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;
import java.util.Arrays;

public class FarmerController {
    private final FarmerDashboardView view;
    private final User user;
    private final CropListingDAO cropDAO = new CropListingDAO();
    private final GovSupplyRequestDAO govDAO = new GovSupplyRequestDAO();
    private final AgriJobDAO jobDAO = new AgriJobDAO();
    private final UserDAO userDAO = new UserDAO();

    public FarmerController(FarmerDashboardView view, User user) {
        this.view = view;
        this.user = user;
        view.setCategoryOptions(cropDAO.getCategories());
        view.setUnitOptions(cropDAO.getUnits());
        view.setJobStatusOptions(Arrays.asList(AgriJobDAO.JOB_STATUSES));
        loadListings();
        loadJobs();
        this.view.getAddListingButton().addActionListener(e -> addListing());
        this.view.getRefreshListingsButton().addActionListener(e -> loadListings());
        this.view.getSubmitGovRequestButton().addActionListener(e -> submitRequest());
        this.view.getPostJobButton().addActionListener(e -> postJob());
        this.view.getUpdateJobStatusButton().addActionListener(e -> updateJobStatus());
        this.view.getLogoutButton().addActionListener(e -> logout());
    }

    private void logout() {
        view.dispose();
        LoginView loginView = new LoginView();
        new LoginController(loginView, userDAO);
        loginView.setVisible(true);
    }

    private void addListing() {
        try {
            String category = (String) view.getCategoryCombo().getSelectedItem();
            String cropName = view.getCropNameField().getText().trim();
            String quantityText = view.getQuantityField().getText().trim();
            String unit = (String) view.getUnitCombo().getSelectedItem();
            String priceText = view.getPriceField().getText().trim();

            if (category == null || category.isEmpty() || cropName.isEmpty() || quantityText.isEmpty() || unit == null || unit.isEmpty() || priceText.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Please fill in all required listing fields.");
                return;
            }

            CropListing listing = new CropListing();
            listing.setSellerId(user.getUserId());
            listing.setCategoryName(category);
            listing.setCropName(cropName);
            listing.setQuantity(Integer.parseInt(quantityText));
            listing.setUnitType(unit);
            listing.setPricePerUnit(Integer.parseInt(priceText));

            if (cropDAO.addListing(listing)) {
                JOptionPane.showMessageDialog(view, "Listing added.");
                loadListings();
            } else {
                JOptionPane.showMessageDialog(view, "Could not add listing. Please check your values.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Quantity and price must be numbers.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Check your input values.");
        }
    }

    private void submitRequest() {
        try {
            GovSupplyRequest request = new GovSupplyRequest();
            request.setFarmerId(user.getUserId());
            request.setSupplyType((String) view.getSupplyTypeCombo().getSelectedItem());
            request.setDetails(view.getRequestDetailsField().getText().trim());
            request.setQuantityNeeded(Integer.parseInt(view.getQuantityNeededField().getText().trim()));
            request.setRequestStatus("SUBMITTED");

            if (govDAO.submitRequest(request)) {
                JOptionPane.showMessageDialog(view, "Request submitted.");
            }
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Check request details.");
        }
    }

    private void postJob() {
        try {
            String serviceType = (String) view.getServiceTypeCombo().getSelectedItem();
            String description = view.getJobDescriptionArea().getText().trim();
            String budgetText = view.getJobBudgetField().getText().trim();

            if (serviceType == null || serviceType.isEmpty() || description.isEmpty() || budgetText.isEmpty()) {
                JOptionPane.showMessageDialog(view, "Please fill in all required job fields.");
                return;
            }

            AgriJob job = new AgriJob();
            job.setPosterId(user.getUserId());
            job.setServiceType(serviceType);
            job.setDescription(description);
            job.setBudget(Integer.parseInt(budgetText));
            job.setStatus("OPEN");

            if (jobDAO.addJob(job)) {
                JOptionPane.showMessageDialog(view, "Job posted successfully.");
                view.getJobDescriptionArea().setText("");
                view.getJobBudgetField().setText("");
                loadJobs();
            } else {
                JOptionPane.showMessageDialog(view, "Could not post job.");
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(view, "Budget must be a number.");
        } catch (Exception ex) {
            JOptionPane.showMessageDialog(view, "Check your job details.");
        }
    }

    private void loadListings() {
        DefaultTableModel model = (DefaultTableModel) view.getListingsTable().getModel();
        model.setRowCount(0);
        List<CropListing> listings = cropDAO.getListingsBySeller(user.getUserId());
        for (CropListing c : listings) {
            model.addRow(new Object[]{c.getListingId(), c.getSellerId(), c.getCategoryName(), c.getCropName(), c.getQuantity(), c.getUnitType(), c.getPricePerUnit()});
        }
    }

    private void loadJobs() {
        DefaultTableModel model = (DefaultTableModel) view.getJobsTable().getModel();
        model.setRowCount(0);
        List<AgriJob> jobs = jobDAO.getJobsByPoster(user.getUserId());
        for (AgriJob j : jobs) {
            model.addRow(new Object[]{j.getJobId(), j.getPosterId(), j.getServiceType(), j.getDescription(), j.getBudget(), j.getStatus()});
        }
    }

    private void updateJobStatus() {
        int row = view.getJobsTable().getSelectedRow();
        if (row == -1) {
            JOptionPane.showMessageDialog(view, "Select a job first.");
            return;
        }
        int jobId = Integer.parseInt(view.getJobsTable().getValueAt(row, 0).toString());
        String newStatus = (String) view.getJobStatusCombo().getSelectedItem();
        if (newStatus == null || newStatus.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Select a status.");
            return;
        }
        if (jobDAO.updateJobStatus(jobId, newStatus)) {
            JOptionPane.showMessageDialog(view, "Job status updated to " + newStatus);
            loadJobs();
        } else {
            JOptionPane.showMessageDialog(view, "Could not update job status.");
        }
    }
}
