package org.example.service.serviceClient;

import org.example.controller.ChatController;
import org.example.service.seviceConnect.ConnectManager;

import java.io.IOException;

public class ClientService{


    ConnectManager connectManager;
    ChatController chatController;
    Thread listenerMessagesFromClients;
    Thread registerNamesNewClients;

    public ClientService() {
    }

    public void generateConnectionToTheServer(String host, int port) {
        this.connectManager = new ConnectManager(host, port);
    }

    public void transferNameUserToTheServer(String userName) {
        if (this.connectManager != null) {
            connectManager.setUserName(userName);
        } else throw new RuntimeException("Подключение к серверу отсутствует!");
    }

    public void startConnection() {

       listeningMessagesFronClients();
    }

    public void launchingTheChat() {
        this.chatController = new ChatController(this);
        chatController.createRegistrationWindow();
        waitingForRegistration();
        chatController.createChatWindow();
    }

    public void waitingForRegistration() {
        synchronized (connectManager) {
            while (!connectManager.isRegistrationUserName()) {
                try {
                    connectManager.wait();
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Ожидание регистрации прервано", e);
                }
            }
        }
    }

//    public void registrationNameOfNewClients(){
//        registerNamesNewClients = new Thread(() -> {
//            String nameUser;
//            try {
//                while (connectManager.isConnection()){
//                    nameUser = connectManager.getReader().readLine();
//                }
//            }
//        }
//    }

    public void listeningMessagesFronClients(){
        listenerMessagesFromClients = new Thread(() ->{
        String message;
        try {
            while (connectManager.isConnection()) {
                message = connectManager.getReader().readLine();
                System.out.println("Получено новое сообщение от сервера -> " + message);
                chatController.transferIncomingMessageToChat(message);
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения входящих сообщений!");
            throw new RuntimeException(e);
        }});
        listenerMessagesFromClients.start();
    }

    public void sendMessageToServer(String message) {
        try {
            if (connectManager.isConnection()) {
                connectManager.getWriter().write(message + "\n");
                connectManager.getWriter().flush();
                System.out.println("Сообщение отправлено на сервер!");
            }
        } catch (IOException e) {
            System.out.println("Ошибка отправки сообщения на сервер!");
            e.printStackTrace();
        }
    }
}
