package org.example.controller;

import org.example.service.serviceClient.ClientService;
import org.example.view.ClientWindow;
import org.example.view.RegistrationWindow;

public class ChatController {

    ClientWindow clientWindow;
    ClientService clientService;
    RegistrationWindow registrationWindow;

    public ChatController(ClientService clientService) {
        this.clientService = clientService;
    }

    public void createChatWindow(){
        this.clientWindow = new ClientWindow(this);
    }

    public void createRegistrationWindow(){
        this.registrationWindow = new RegistrationWindow(this);
    }

    public void transferIncomingMessageToChat(String message){
        clientWindow.showingIncomingMessageToChat(message);
    }

    public void transferOutcomingMessageToServer(String message){
        clientService.sendMessageToServer(message);
    }

    public void transferNameUserToTheServer(String userName){
        clientService.transferNameUserToTheServer(userName);
    }

}
