package org.example.service;


import org.example.model.Client;

import java.io.IOException;

public class ClientHandler implements Runnable{

    private Client client;
    private ServerService serverService;

    public ClientHandler(Client client, ServerService serverService) {
        this.client = client;
        this.serverService = serverService;
    }

    @Override
    public void run() {
        try{
            String message;
            while ((message = client.getReader().readLine()) != null){
                System.out.println("Получено новое сособщение от клиента " + client.getNameUser() + " -> " + message);
                message = client.getNameUser() + " : " + message;
                serverService.broadcastMessage(message, client);
            }
        }catch (IOException e) {
            e.printStackTrace();
        }
    }
}
