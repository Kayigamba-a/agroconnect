package agroconnect.util;

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;

public class SocketServer implements Runnable {
    private final int port;
    private ServerSocket serverSocket;
    private volatile boolean running;

    public SocketServer(int port) {
        this.port = port;
    }

    public void start() {
        Thread thread = new Thread(this, "AgroConnectSocketServer");
        thread.setDaemon(true);
        thread.start();
    }

    public void stop() {
        running = false;
        if (serverSocket != null && !serverSocket.isClosed()) {
            try {
                serverSocket.close();
            } catch (IOException ignored) {
            }
        }
    }

    @Override
    public void run() {
        try (ServerSocket server = new ServerSocket(port)) {
            this.serverSocket = server;
            this.running = true;
            System.out.println("Socket server listening on port " + port);

            while (running) {
                try {
                    Socket client = server.accept();
                    handleClient(client);
                } catch (IOException e) {
                    if (running) {
                        System.err.println("Socket accept failed: " + e.getMessage());
                    }
                }
            }
        } catch (IOException e) {
            System.err.println("Could not start socket server on port " + port + ": " + e.getMessage());
        }
    }

    private void handleClient(Socket client) {
        try (Socket socket = client;
             BufferedReader reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
             PrintWriter writer = new PrintWriter(socket.getOutputStream(), true)) {

            String request = reader.readLine();
            if (request != null) {
                if ("PING".equalsIgnoreCase(request.trim())) {
                    writer.println("PONG");
                } else {
                    writer.println("UNKNOWN COMMAND");
                }
            }
        } catch (IOException e) {
            System.err.println("Socket client handling error: " + e.getMessage());
        }
    }
}
