package com.itakademija;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {
    public static void main(String[] args) {


        while (true) {

            System.out.println("listening...");
            try (ServerSocket serverSocket = new ServerSocket(1080);
                 Socket socket = serverSocket.accept();
                 BufferedReader bis = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                 PrintWriter out = new PrintWriter(socket.getOutputStream())) {

                int broj1 = Integer.parseInt(bis.readLine());
                int broj2 = Integer.parseInt(bis.readLine());

                int zbir = broj1 + broj2;
                System.out.println("Primljeni brojevi: " +broj1 + " i " + broj2 + ", zbir: " + zbir);

                out.println(zbir);

            } catch (IOException exc) {
                System.out.println(exc.getMessage());
            }
        }
    }
}
