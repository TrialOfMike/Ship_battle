package net.shipbattle.server;

import java.io.*;

import java.net.Socket;

class ClientHandler implements Runnable {
    private Socket conn;

    public ClientHandler(Socket conn) {
        this.conn = conn;
    }

    @Override
    public void run() {
        try (
                BufferedReader in = new BufferedReader(new InputStreamReader(conn.getInputStream()));
                PrintWriter out = new PrintWriter(conn.getOutputStream())
                ) {
            String data;
            while ((data = in.readLine()) != null) {
                System.out.println(data);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
