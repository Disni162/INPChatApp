package lk.ijse;

import java.io.*;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Scanner;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Server {

    private static final int PORT = 7070;
    private static final int MAX_CLIENTS = 10;

    public static void main(String[] args) {
        ExecutorService pool = Executors.newFixedThreadPool(MAX_CLIENTS);

        try (ServerSocket serverSocket = new ServerSocket(PORT)) {
            System.out.println("Server started on port " + PORT);

            while (true) {
                Socket clientSocket = serverSocket.accept();
                System.out.println("New client connected: ");

                pool.execute(new ClientHandler(clientSocket));
            }

        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    static class ClientHandler implements Runnable {
        private Socket socket;
        private DataInputStream input;
        private DataOutputStream output;

        public ClientHandler(Socket socket) {
            this.socket = socket;
            try {
                input = new DataInputStream(socket.getInputStream());
                output = new DataOutputStream(socket.getOutputStream());
            } catch (IOException e) {
                System.out.println("Error initializing client handler: " + e.getMessage());
            }
        }

        @Override
        public void run() {
            try {
                output.writeUTF("Welcome to the server");

                while (true) {
                    String msg = input.readUTF();
                    System.out.println("Client : " + msg);

                    if (msg.equalsIgnoreCase("exit")) {
                        System.out.println("Client  disconnected.");
                        break;
                    }

                    output.writeUTF("Server received: " + msg);
                    output.flush();
                }
            } catch (IOException e) {
                System.out.println("Client disconnected " );
            } finally {
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }
    }
    }

