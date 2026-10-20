package net.shipbattle.client;

import java.net.*;
import java.io.*;
import java.util.Scanner;

public class Client {
    public static void main() throws InterruptedException {
        Scanner scan = new Scanner(System.in);

        System.out.println("Введите ip сервера");
        String host = scan.nextLine();
        try (
                Socket s = new Socket(host, 2500);
                PrintWriter out = new PrintWriter(s.getOutputStream());
                BufferedReader in = new BufferedReader(new InputStreamReader(s.getInputStream()));
            ) {
            out.println("LOL");
        } catch (Exception e) {
            System.err.println("Извините, произошла ошибка.");
            e.printStackTrace();
            System.err.println("Программа не будет продолжать работу после ошибки");
        }
    }
}
