package org.example.repository;

import org.example.model.Client;

import java.util.ArrayList;

public class ClientRepository {

    ArrayList<Client> clientsStorage;

    public ClientRepository() {
        this.clientsStorage = new ArrayList<>();
    }

    public ArrayList<Client> getClientsStorage() {
        return new ArrayList<>(clientsStorage);
    }

    public void addClient(Client client){
        clientsStorage.add(client);
    }

    public void deleteClientFromStorage(Client client){
        clientsStorage.remove(client);
    }
}
