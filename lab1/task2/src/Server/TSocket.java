package Server;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;


public class TSocket extends Thread {
    public static int port = 8080;
    public static int size = 4096;
    public Socket socket;

    public TSocket(Socket socket) {
        this.socket = socket;
    }

    @Override
    public void run() {
        try {
            listening(socket);
        } catch (IOException e) {
            System.out.printf("Connection with [%s] interrupted", Thread.currentThread().getName());
        } catch (InterruptedException e) {
            System.out.printf("Connection with [%s] interrupted", Thread.currentThread().getName());
        }
    }

    public static void listening(Socket socket) throws IOException, InterruptedException {
        InetSocketAddress client = (InetSocketAddress) socket.getRemoteSocketAddress();
        boolean isConnected = true;
        System.out.printf("Connection with [%s] successful", Thread.currentThread().getName());

        while (isConnected) {
            isConnected = read(socket);
            Thread.sleep(5000);
            if (isConnected) send(socket);
        }

        sendClose(socket);


    }

    public static boolean read(Socket socket) throws IOException {
        InetSocketAddress client = (InetSocketAddress) socket.getRemoteSocketAddress();
        StringBuilder request = new StringBuilder();
        InputStream stream = socket.getInputStream();
        while(true){
            request.append((char)stream.read());
            if((request.length()>=3)&&(request.substring(request.length()-3).toString().equals("END"))) break;
        }

        System.out.printf("Request from [%s]: " + request.toString(), Thread.currentThread().getName());

        if ((request.length()>=7)&&(request.substring((request.length()-7), (request.length()-3)).equals("STOP"))) return false;
        else return true;
    }

    public static void send(Socket socket) throws IOException {
        OutputStream stream = socket.getOutputStream();
        String response = "Dada ya vas slyshu";
        stream.write(response.getBytes());
        System.out.printf("Response for [%s]: " + response, Thread.currentThread().getName());
    }

    public static void sendClose(Socket socket) throws IOException {
        OutputStream stream = socket.getOutputStream();
        String response = "Connection closed";
        stream.write(response.getBytes());
        System.out.println(response);
    }

    public static void timer() throws InterruptedException {
        for (int i = 5; i >= 0; i--) {
            System.out.printf("New try in %d seconds...\n", i);
            Thread.sleep(1000);
        }
    }
}
