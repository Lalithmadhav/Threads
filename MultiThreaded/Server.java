import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server {
    public Consumer<Socket> getConsumer(){
        return (clientSocket) -> {
            try {
                PrintWriter printWriter = new PrintWriter(clientSocket.getOutputStream(), true);
                printWriter.println("Hello from Server.");
                printWriter.close();
                clientSocket.close();
            } catch (Exception e) {
                e.printStackTrace();
            }
        };
    }
    public static void main(String[] args) {
        int port = 8010;
        Server server = new Server();
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            serverSocket.setSoTimeout(70000);
            System.out.println("System is listening to port : "+port);
            while (true) {
                Socket acceptedConnection = serverSocket.accept();
                Thread thread = new Thread(() -> server.getConsumer().accept(acceptedConnection));
                thread.start();
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
