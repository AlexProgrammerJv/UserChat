package org.example.view;


import org.example.controller.ChatController;
import org.example.service.serviceClient.ClientService;

import javax.swing.*;
import java.awt.*;

public class ClientWindow extends JFrame {
    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;

    JButton btnSendMessage, btnExit;
    JTextArea messageArea;
    JTextField inputField;
    ChatController chatController;

    public ClientWindow(ChatController chatController) {
        this.chatController = chatController;
        chatApp();
    }

    public void chatApp() {
        setTitle("Чат");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(WIDTH,HEIGHT);
        setLayout(new BorderLayout());
        btnSendMessage = new JButton("Send");
        btnSendMessage.addActionListener(e -> sendMessageToServer());
        inputField = new JTextField(300);
        inputField.addActionListener(e -> sendMessageToServer());

        // Верхняя панель (FlowLayout)
        JPanel topPanelAdressee = new JPanel(new GridLayout(1,2));
        JPanel topPanel = new JPanel(new GridLayout(1,2));
        topPanel.add(new JLabel("Chat :"));
        topPanelAdressee.add(new JLabel("Addressee :"));
        JTextField inputAAddressee = new JTextField();
        topPanelAdressee.add(inputAAddressee);
        topPanel.add(topPanelAdressee);
        add(topPanel, BorderLayout.NORTH);

        // Центр (JTextArea в ScrollPane)
        messageArea = new JTextArea();
        messageArea.setEditable(false);
        JScrollPane scrollPane = new JScrollPane(messageArea);
        JPanel centrePanel = new JPanel(new GridLayout(2, 1));
        JPanel centrePanel1 = new JPanel(new GridLayout(1, 2));
        centrePanel.add(scrollPane);
        centrePanel1.add(inputField);
        centrePanel1.add(btnSendMessage);
        centrePanel.add(centrePanel1);
        add(centrePanel, BorderLayout.CENTER);

        // Нижняя панель (GridLayout)
        btnExit = new JButton("Exit");
        btnExit.addActionListener(e -> System.exit(0));
        add(btnExit, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void sendMessageToServer() {
        String message = inputField.getText();
        System.out.println(message);
        if (!message.isEmpty()) {
            chatController.transferOutcomingMessageToServer(message);
            showingIncomingMessageToChat("Вы : " + message);
        }
    }

    public void showingIncomingMessageToChat(String message) {
        System.out.println(message);
        if (message != null) {
            messageArea.append(message + "\n");
        }
    }

}

