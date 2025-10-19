package org.example;

import org.example.service.serviceClient.ClientService;

public class Client {
    public static void main(String[] args) {
        System.out.println("Ожидание запуска сервера.....");
        try{
            Thread.sleep(5000);
        } catch(InterruptedException e){
            Thread.currentThread().interrupt();
            return;
        }
        System.out.println("Попытка подключения к суерверу......");
        ClientService clientService = new ClientService();
        clientService.generateConnectionToTheServer("localhost", 8080);
        clientService.launchingTheChat();
        clientService.startConnection();
    }
}