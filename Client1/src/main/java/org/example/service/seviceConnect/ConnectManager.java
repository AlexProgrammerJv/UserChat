package org.example.service.seviceConnect;

import java.io.*;
import java.net.Socket;

public class ConnectManager{

    private String userName;
    private boolean isRegistrationUserName;
    private Socket socket;
    private BufferedReader reader;
    private BufferedWriter writer;
    private connectionStatus status = connectionStatus.CONNECTED;

    private enum connectionStatus{
        CONNECTED, DISCONNECTED;
    }

    public ConnectManager(String host, int port) {
        this.isRegistrationUserName = false;
        try {
            this.socket = new Socket(host, port);
            reader = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            writer = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
            System.out.println("Подключение к серверу прошло успешно!");
        }
        catch (IOException e){
            closableConnection();
            e.printStackTrace();
            System.out.println("Подключение к серверу не удалось!");
        }
    }

    public boolean isConnection(){
        return status == connectionStatus.CONNECTED;
    }

    public void closableConnection(){
        try {
            if(writer != null) writer.close();
            if(reader != null) reader.close();
            if(socket != null) socket.close();
        } catch (IOException e) {
            e.printStackTrace();
        }
        status = connectionStatus.DISCONNECTED;
    }

    public void setUserName(String userName){
        this.userName = userName;
        try {
            writer.write(userName);
            writer.newLine();
            writer.flush();
            synchronized (this) {
                this.isRegistrationUserName = true;
                this.notifyAll();
            }
        }catch (IOException e) {
            e.printStackTrace();
            System.out.println("Ошибка регистрации пользователя на сервере!");
        }
    }

    public boolean isRegistrationUserName(){
        return isRegistrationUserName;
    }

    public BufferedReader getReader() {
        return reader;
    }

    public BufferedWriter getWriter() {
        return writer;
    }
}
