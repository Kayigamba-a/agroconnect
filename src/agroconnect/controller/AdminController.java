package agroconnect.controller;

import agroconnect.dao.ReportDisputeDAO;
import agroconnect.dao.UserDAO;
import agroconnect.model.ReportDispute;
import agroconnect.model.User;
import agroconnect.view.AdminDashboardView;
import agroconnect.view.LoginView;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.util.List;

public class AdminController {
    private final AdminDashboardView view;
    private final UserDAO userDAO = new UserDAO();
    private final ReportDisputeDAO reportDAO = new ReportDisputeDAO();

    public AdminController(AdminDashboardView view) {
        this.view = view;
        loadData();
        this.view.getRefreshButton().addActionListener(e -> loadData());
        this.view.getApproveButton().addActionListener(e -> updateSelectedUser("APPROVED"));
        this.view.getSuspendButton().addActionListener(e -> updateSelectedUser("SUSPENDED"));
        this.view.getSetPendingButton().addActionListener(e -> updateSelectedUser("PENDING"));
        this.view.getAddUserButton().addActionListener(e -> addUser());
        this.view.getLogoutButton().addActionListener(e -> logout());
    }

    private void logout() {
        view.dispose();
        LoginView loginView = new LoginView();
        new LoginController(loginView, userDAO);
        loginView.setVisible(true);
    }

    private void loadData() {
        DefaultTableModel pendingModel = (DefaultTableModel) view.getPendingUsersTable().getModel();
        pendingModel.setRowCount(0);
        List<User> pendingUsers = userDAO.getPendingUsers();
        for (User u : pendingUsers) {
            pendingModel.addRow(new Object[]{u.getUserId(), u.getFullName(), u.getPhoneNumber(), u.getRole(), u.getAccountStatus(), u.getLocation()});
        }

        DefaultTableModel allUsersModel = (DefaultTableModel) view.getAllUsersTable().getModel();
        allUsersModel.setRowCount(0);
        List<User> allUsers = userDAO.getAllUsers();
        for (User u : allUsers) {
            allUsersModel.addRow(new Object[]{u.getUserId(), u.getFullName(), u.getPhoneNumber(), u.getRole(), u.getAccountStatus(), u.getLocation()});
        }

        DefaultTableModel reportModel = (DefaultTableModel) view.getReportsTable().getModel();
        reportModel.setRowCount(0);
        List<ReportDispute> reports = reportDAO.getAllReports();
        for (ReportDispute r : reports) {
            reportModel.addRow(new Object[]{r.getReportId(), r.getReporterId(), r.getReportedUserId(), r.getReason(), r.getAdminAction(), r.getStatus(), r.getReportedAt()});
        }
    }

    private int getSelectedUserId() {
        int row = view.getAllUsersTable().getSelectedRow();
        if (row != -1) {
            return Integer.parseInt(view.getAllUsersTable().getValueAt(row, 0).toString());
        }
        row = view.getPendingUsersTable().getSelectedRow();
        if (row != -1) {
            return Integer.parseInt(view.getPendingUsersTable().getValueAt(row, 0).toString());
        }
        return -1;
    }

    private void updateSelectedUser(String status) {
        int userId = getSelectedUserId();
        if (userId == -1) {
            JOptionPane.showMessageDialog(view, "Select a user first.");
            return;
        }
        if (userDAO.updateUserStatus(userId, status)) {
            JOptionPane.showMessageDialog(view, "User status updated to " + status);
            loadData();
        } else {
            JOptionPane.showMessageDialog(view, "Could not update the user status.");
        }
    }

    private void addUser() {
        String fullName = view.getFullNameField().getText().trim();
        String phone = view.getPhoneField().getText().trim();
        String password = new String(view.getPasswordField().getPassword()).trim();
        String role = (String) view.getRoleCombo().getSelectedItem();
        String status = (String) view.getStatusCombo().getSelectedItem();
        String location = view.getLocationField().getText().trim();

        if (fullName.isEmpty() || phone.isEmpty() || password.isEmpty() || location.isEmpty()) {
            JOptionPane.showMessageDialog(view, "Fill in all user fields first.");
            return;
        }

        User user = new User();
        user.setFullName(fullName);
        user.setPhoneNumber(phone);
        user.setPassword(password);
        user.setRole(role);
        user.setAccountStatus(status);
        user.setLocation(location);

        if (userDAO.addUser(user)) {
            JOptionPane.showMessageDialog(view, "User added successfully.");
            clearForm();
            loadData();
        } else {
            JOptionPane.showMessageDialog(view, "Could not add user. The phone number may already exist.");
        }
    }

    private void clearForm() {
        view.getFullNameField().setText("");
        view.getPhoneField().setText("");
        view.getPasswordField().setText("");
        view.getRoleCombo().setSelectedIndex(0);
        view.getStatusCombo().setSelectedItem("APPROVED");
        view.getLocationField().setText("");
    }
}
