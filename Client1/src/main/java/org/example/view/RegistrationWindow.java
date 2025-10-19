package org.example.view;

import org.example.controller.ChatController;

import javax.swing.*;
import java.awt.*;

public class RegistrationWindow extends JFrame {

    private static final int WIDTH = 400;
    private static final int HEIGHT = 400;

    JButton btnSendUserName;
    JTextField inputField;
    ChatController chatController;
    JFrame frame;

    public RegistrationWindow(ChatController chatController){
        this.chatController = chatController;
        showRegistrationWindow();
    }

    public void showRegistrationWindow(){
        // Создаем главное окно
        frame = new JFrame("Регистрация пользователя");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setSize(WIDTH, HEIGHT);
        frame.setLocationRelativeTo(null); // Центрируем окно

        // Создаем главную панель с BorderLayout
        JPanel mainPanel = new JPanel(new BorderLayout());
        mainPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        // Панель для ввода имени (верхняя часть)
        JPanel topPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        JLabel nameLabel = new JLabel("Имя пользователя:");
        inputField = new JTextField(15);
        inputField.addActionListener(e -> getUserNameFromField());

        topPanel.add(nameLabel);
        topPanel.add(inputField);

        // Центральная панель с кнопкой
        JPanel centerPanel = new JPanel(new GridBagLayout());
        btnSendUserName = new JButton("Подключиться к чату!");
        btnSendUserName.setPreferredSize(new Dimension(170, 40));
        btnSendUserName.addActionListener(e -> getUserNameFromField());

        centerPanel.add(btnSendUserName);

        // Добавляем панели на главную панель
        mainPanel.add(topPanel, BorderLayout.NORTH);
        mainPanel.add(centerPanel, BorderLayout.CENTER);

        // Добавляем главную панель в окно
        frame.add(mainPanel);

        // Делаем окно видимым
        frame.setVisible(true);
    }

    public void getUserNameFromField(){
        String nameUser = inputField.getText();
        if (nameUser != null){
            System.out.println(nameUser);
            this.chatController.transferNameUserToTheServer(nameUser);
            frame.dispose();
        }
    }
}
