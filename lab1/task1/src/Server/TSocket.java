package Server;

import java.io.*;
import java.net.InetSocketAddress;
import java.net.ServerSocket;
import java.net.Socket;


public class TSocket {
    public static int port = 8080;
    public static int size = 4096;

    public static void main(String[] args) throws IOException, InterruptedException {

        connect();

    }

    public static void connect() throws IOException, InterruptedException {
        System.out.println("Creating socket");
        try (ServerSocket serverSocket = new ServerSocket(port)){
           System.out.println("Creating successful");
           while(true){
               System.out.println("Waiting for connection...");
               try(Socket socket = serverSocket.accept()){
                listening(socket);
               }
               catch (Exception error){
                   System.out.println("Connection filed");
                   timer();
               }
           }
        } catch (IOException | InterruptedException error) {
            System.out.printf("Creating failed");
            throw error;
        }

    }

    public static void listening(Socket socket) throws IOException, InterruptedException {
        InetSocketAddress client = (InetSocketAddress) socket.getRemoteSocketAddress();
        String request;
        boolean isConnected=true;
        System.out.println("Connection with client successful");

        while(isConnected){
            isConnected = read(socket);
            Thread.sleep(5000);
            if(isConnected) send(socket);
        }

        sendClose(socket);


    }

    public static boolean read(Socket socket) throws IOException {
        byte[] buffer = new byte[size];
        int bytesToRead;
        String request;
        InputStream stream = socket.getInputStream();

        bytesToRead=stream.read(buffer);
        request = new String(buffer, 0, bytesToRead);

        System.out.println("Request: " + request);

        if(request.equals("safeword")) return false;
        else return true;
    }

    public static void send(Socket socket) throws IOException {
        OutputStream stream = socket.getOutputStream();
        String response ="я вас ебал. » вас, и вас,\n и вы не пр€чьтесь тоже,\n а вас € выебу сейчас,\n а вас - немного позже";
        stream.write(response.getBytes());
        System.out.println("Response: " + response);
    }

    public static void sendClose(Socket socket) throws IOException {
        OutputStream stream = socket.getOutputStream();
        String response ="Connection closed";
        stream.write(response.getBytes());
        System.out.println(response);
    }

    public static void timer() throws InterruptedException {
        for(int i=5;i>=0; i--){
            System.out.printf("New try in %d seconds...\n", i);
            Thread.sleep(1000);
        }
    }
}
