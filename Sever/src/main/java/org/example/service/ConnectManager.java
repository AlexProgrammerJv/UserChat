package org.example.service;

import org.example.model.Client;
import org.example.model.Server;
import org.example.repository.ClientRepository;

import java.io.*;
import java.net.Socket;

public class ConnectManager{

    private final Server server;
    private final ClientRepository clientRepository;
    private ServerService serverService;


    public ConnectManager(Server server, ClientRepository clientRepository) throws IOException {
        this.server = server;
        this.clientRepository = clientRepository;
    }

    public void startServer(ServerService service) throws IOException {
        registrationOfConnectedClients(service);
    }

    private void registrationOfConnectedClients(ServerService service) throws IOException {
        try {
            while (!server.getServerSocket().isClosed()) {
                Socket socket = server.getServerSocket().accept();
                Client client = new Client(socket);
                clientRepository.addClient(client);

                System.out.println("Подключен новый пользователь с именем: "
                        + client.getNameUser());
//                service.sendingNameToClients(client);
                Thread clientsCommunicationThread = new Thread(new ClientHandler(client, service));
                clientsCommunicationThread.start();
            }
        }catch (IOException e){
            e.printStackTrace();
        }
        finally {
            server.getServerSocket().close();
        }
    }

    public ServerService getServerService(){
        return this.serverService;
    }

    public boolean isConnectedServer(){
        return server.getServerSocket().isClosed();
    }

    public ClientRepository getClientRepository() {
        return clientRepository;
    }

}
