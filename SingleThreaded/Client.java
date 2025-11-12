import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.InetAddress;
import java.net.Socket;
import java.net.UnknownHostException;

public class Client {
    public void run() throws UnknownHostException,IOException{
        int port = 8010;
        InetAddress address = InetAddress.getByName("localhost");
        try (Socket socket = new Socket(address, port);){
            System.out.println("Socket is from address : "+address+" port : "+port);
            PrintWriter toServer = new PrintWriter(socket.getOutputStream());
            BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            
            String messageFromServer = fromServer.readLine();
            System.out.println("Response from the Server is : "+messageFromServer);
            toServer.println("Hello from Client");
            System.out.println("Message sent to Server.");
            // toServer.println("Hello from Client x2");
            // System.out.println("Message sent to Server 2nd time");
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void main(String args[]){
        try {
            Client client = new Client();
            client.run();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
