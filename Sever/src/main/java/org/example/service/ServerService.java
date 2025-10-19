package org.example.service;


import org.example.model.Client;
import org.example.model.Server;
import org.example.repository.ClientRepository;

import java.io.BufferedWriter;
import java.io.IOException;

public class ServerService {

    private final ConnectManager connectManager;
    private final ClientRepository clientRepository;


    public ServerService(Server server) throws IOException {
        this.clientRepository = new ClientRepository();
        this.connectManager = new ConnectManager(server, this.clientRepository);
    }

    public void startServer() throws IOException {
        this.connectManager.startServer(this);
    }

//    public void sendingNameToClients(Client current){
//        for (Client client : clientRepository.getClientsStorage()) {
//            if (!current.equals(client)) {
//                try {
//                    BufferedWriter writer = client.getWriter();
//                    writer.write(client.getNameUser());
//                    writer.newLine();
//                    writer.flush();
//                    System.out.println("Отправка имени зарегистрированного юзера остальным клиентам ->"
//                            + client.getNameUser());
//                }catch (IOException e){
//                    e.printStackTrace();
//                    System.out.println("Ошибка отправки имени нового юзера");
//                }
//            }
//        }
//    }

    public void broadcastMessage(String message, Client current){
        for (Client client : clientRepository.getClientsStorage()) {
            if (!client.equals(current)) {
                try{
                    BufferedWriter writer = client.getWriter();
                    writer.write(message + "\n");
                    writer.flush();
                    System.out.println("Отправка сообщения " + message + " клиенту ->" + client.getNameUser() );
                } catch (IOException e){
                    e.printStackTrace();
                }
            }
        }
    }
}
