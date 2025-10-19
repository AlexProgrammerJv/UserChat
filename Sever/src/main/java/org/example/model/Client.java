package org.example.model;

import java.io.*;
import java.net.Socket;

public class Client {

    private String nameUser;
    private static Long id = 0L;
    private Socket socket;
    private BufferedWriter writer;
    private BufferedReader reader;

    public Client(Socket socket) {
        this.socket = socket;
        id++;
        try {
            this.reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            this.writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            nameUser = reader.readLine();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }

    public String getNameUser() {
        return nameUser;
    }

    public Socket getSocket() {
        return socket;
    }

    public Long getId() {
        return id;
    }

    public BufferedWriter getWriter() {
        return writer;
    }

    public BufferedReader getReader() {
        return reader;
    }

    @Override
    public String toString() {
        return "Client{" +
                "nameUser='" + nameUser + '\'' +
                ", id=" + id +
                ", socket=" + socket +
                '}';
    }
}
