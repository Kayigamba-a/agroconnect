package agroconnect.view;

import javax.swing.*;
import java.awt.*;

public class LoginView extends JFrame {
    private JTextField phoneField;
    private JPasswordField passwordField;
    private JComboBox<String> roleComboBox;
    private JButton loginButton;
    private JLabel messageLabel;

    public LoginView() {
        setTitle("AgroConnect Rwanda - Login");
        setSize(520, 360);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        JPanel header = new JPanel();
        header.setBackground(new Color(39, 80, 10));
        JLabel title = new JLabel("AgroConnect Rwanda");
        title.setForeground(Color.WHITE);
        title.setFont(new Font("SansSerif", Font.BOLD, 24));
        header.add(title);

        JPanel form = new JPanel(new GridBagLayout());
        form.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 8, 8, 8);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        gbc.gridx = 0; gbc.gridy = 0;
        form.add(new JLabel("<html>Phone Number <font color='red'>*</font></html>"), gbc);
        gbc.gridx = 1;
        phoneField = new JTextField(15);
        form.add(phoneField, gbc);

        gbc.gridx = 0; gbc.gridy = 1;
        form.add(new JLabel("<html>Password <font color='red'>*</font></html>"), gbc);
        gbc.gridx = 1;
        passwordField = new JPasswordField(15);
        form.add(passwordField, gbc);

        gbc.gridx = 0; gbc.gridy = 2;
        form.add(new JLabel("Role:"), gbc);
        gbc.gridx = 1;
        roleComboBox = new JComboBox<>(new String[]{"ADMIN", "FARMER", "BUYER", "MARKET_OVERSIGHT", "GOVERNMENT"});
        form.add(roleComboBox, gbc);

        gbc.gridx = 1; gbc.gridy = 3;
        loginButton = new JButton("Login");
        form.add(loginButton, gbc);

        gbc.gridx = 1; gbc.gridy = 4;
        messageLabel = new JLabel(" ");
        messageLabel.setForeground(Color.RED);
        form.add(messageLabel, gbc);

        add(header, BorderLayout.NORTH);
        add(form, BorderLayout.CENTER);
    }

    public JTextField getPhoneField() { return phoneField; }
    public JPasswordField getPasswordField() { return passwordField; }
    public JComboBox<String> getRoleComboBox() { return roleComboBox; }
    public JButton getLoginButton() { return loginButton; }
    public JLabel getMessageLabel() { return messageLabel; }
}
