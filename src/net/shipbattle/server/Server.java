package net.shipbattle.server;

import java.net.*;

public class Server {
    public static void main(String[] args) {
        int port = 90;
        try (
                ServerSocket s = new ServerSocket(port);
                ) {
            while (true) {
                Socket conn = s.accept();
                new Thread(new ClientHandler(conn)).start();
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}

