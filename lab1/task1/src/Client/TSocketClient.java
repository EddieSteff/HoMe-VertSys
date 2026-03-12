package Client;

import java.io.IOException;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.Socket;
import java.util.Scanner;


public class TSocketClient {
    public static int port = 8080;
    public static int size = 4096;

    public static void main(String[] args) throws IOException, InterruptedException {
        runClient();
    }

    public static void runClient() throws IOException, InterruptedException {
        boolean isConnected = true;
        while(isConnected) {
            try (Socket socket = new Socket("localhost", port)) {

                while (isConnected) {
                    isConnected = send(socket);
                    read(socket);
                }

                socket.close();
            } catch (Exception error) {
                System.out.println("Connection failed");
                timer();
            }
        }
    }


    public static boolean send(Socket socket) throws IOException {
        Scanner in = new Scanner(System.in);
        String request;

        System.out.print("Send request: ");
        OutputStream stream = socket.getOutputStream();

        request=in.next();
        stream.write(request.getBytes());
        stream.flush();

        if(request.equals("safeword")) return false;
        else return true;
    }

    public static void read(Socket socket) throws IOException {
        InputStream stream = socket.getInputStream();
        byte[] buffer = new byte[size];
        String response;

        int bytesToRead = stream.read(buffer);
        response = new String(buffer, 0, bytesToRead);

        System.out.println("Response: " + response);

    }

    public static void timer() throws InterruptedException {
        for(int i=5;i>=0; i--){
            System.out.printf("New try in %d seconds...\n", i);
            Thread.sleep(1000);
        }
    }

}
