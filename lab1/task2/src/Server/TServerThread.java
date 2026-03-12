package Server;

import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;



public class TServerThread {
    public static int port = 8080;

    public static void main(String[] args) throws IOException, InterruptedException {
        connect();
    }

    public static void connect() throws IOException, InterruptedException {
        System.out.println("Creating socket");
        try (ServerSocket serverSocket = new ServerSocket(port)){
           System.out.println("Creating successful");
           while(true){
               System.out.println("Waiting for connection...");
               try{
                   Socket socket = serverSocket.accept();
                new TSocket(socket).start();
                System.out.println("Connected successfully");
               }
               catch (Exception error){
                   System.out.println("Connection failed");
                   timer();
               }
           }
        } catch (IOException | InterruptedException error) {
            System.out.printf("Creating failed");
            throw error;
        }

    }

    public static void timer() throws InterruptedException {
        for(int i=5;i>=0; i--){
            System.out.printf("New try in %d seconds...\n", i);
            Thread.sleep(1000);
        }
    }
}
