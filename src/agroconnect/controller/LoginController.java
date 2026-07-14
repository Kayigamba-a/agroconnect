package agroconnect.controller;

import agroconnect.dao.UserDAO;
import agroconnect.model.User;
import agroconnect.view.*;

public class LoginController {
    private final LoginView view;
    private final UserDAO userDAO;

    public LoginController(LoginView view, UserDAO userDAO) {
        this.view = view;
        this.userDAO = userDAO;
        this.view.getLoginButton().addActionListener(e -> loginUser());
    }

    private void loginUser() {
        String phone = view.getPhoneField().getText().trim();
        String password = new String(view.getPasswordField().getPassword());
        String role = (String) view.getRoleComboBox().getSelectedItem();

        if (phone.isEmpty() || password.isEmpty()) {
            view.getMessageLabel().setText("Enter phone and password.");
            return;
        }

        User user = userDAO.getUserByPhone(phone);
        if (user == null) {
            String dbError = userDAO.getLastErrorMessage();
            if (dbError != null) {
                view.getMessageLabel().setText("Database error: " + dbError);
            } else {
                view.getMessageLabel().setText("Phone number not found.");
            }
            return;
        }

        if (!password.equals(user.getPassword())) {
            view.getMessageLabel().setText("Invalid password.");
            return;
        }

        if (!"APPROVED".equals(user.getAccountStatus())) {
            view.getMessageLabel().setText("Account status is " + user.getAccountStatus() + ".");
            return;
        }

        if (!role.equals(user.getRole())) {
            view.getMessageLabel().setText("Selected role does not match user role. Your role is " + user.getRole() + ".");
            return;
        }

        view.dispose();

        switch (user.getRole()) {
            case "ADMIN":
                AdminDashboardView adminView = new AdminDashboardView(user);
                new AdminController(adminView);
                adminView.setVisible(true);
                break;
            case "FARMER":
                FarmerDashboardView farmerView = new FarmerDashboardView(user);
                new FarmerController(farmerView, user);
                farmerView.setVisible(true);
                break;
            case "BUYER":
                BuyerDashboardView buyerView = new BuyerDashboardView(user);
                new BuyerController(buyerView, user);
                buyerView.setVisible(true);
                break;
            case "MARKET_OVERSIGHT":
                MarketOversightDashboardView marketView = new MarketOversightDashboardView(user);
                new MarketOversightController(marketView);
                marketView.setVisible(true);
                break;
            case "GOVERNMENT":
                GovernmentDashboardView govView = new GovernmentDashboardView(user);
                new GovernmentController(govView);
                govView.setVisible(true);
                break;
            default:
                break;
        }
    }
}
