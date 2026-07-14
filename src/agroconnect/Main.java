package agroconnect;

import agroconnect.controller.LoginController;
import agroconnect.dao.UserDAO;
import agroconnect.util.SocketServer;
import agroconnect.view.LoginView;

import javax.swing.*;

public class Main {
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> {
            SocketServer socketServer = new SocketServer(9090);
            socketServer.start();

            LoginView view = new LoginView();
            UserDAO userDAO = new UserDAO();
            new LoginController(view, userDAO);
            view.setVisible(true);
        });
    }
}
