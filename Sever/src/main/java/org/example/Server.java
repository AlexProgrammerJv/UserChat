package org.example;

import org.example.service.ServerService;

import java.io.IOException;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Server {
    public static void main(String[] args) {
        try {
            org.example.model.Server server = new org.example.model.Server(8080);
            ServerService serverService = new ServerService(server);
            serverService.startServer();
        } catch (IOException e) {
            throw new RuntimeException(e);
        }
    }
    }