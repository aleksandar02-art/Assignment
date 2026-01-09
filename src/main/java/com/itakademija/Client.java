package com.itakademija;

import java.io.BufferedOutputStream;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.net.Socket;
import java.util.Scanner;
import java.io.*;
import java.net.*;

import static java.lang.System.in;


public class Client {
    public static void main(String[] args) {

        try(Socket socket = new Socket("localhost",1080);
            BufferedReader bis = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            PrintWriter out = new PrintWriter(socket.getOutputStream(),true);
            Scanner scanner = new Scanner(System.in)){

            System.out.println("Unesite prvi broj: ");
            int broj1 = scanner.nextInt();
            System.out.println("Unesite drugi broj: ");
            int broj2 = scanner.nextInt();

            out.println(broj1);
            out.println(broj2);

            String rezultat = bis.readLine();
            System.out.println("Zbir brojeva je: " + rezultat);
        }catch (IOException exc){
            System.out.println(exc.getMessage());
        }
    }
}
