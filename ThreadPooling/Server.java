import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.concurrent.ExecutorCompletionService;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.function.Consumer;

public class Server {
    private final ExecutorService threadPool;
    public Server(int poolSize) {
        this.threadPool = Executors.newFixedThreadPool(poolSize);
    }
    public void handleClient(Socket acceptedConnection) {
        try {
            PrintWriter printWriter = new PrintWriter(acceptedConnection.getOutputStream(), true);
            printWriter.println("Hello from Server to "+acceptedConnection.getInetAddress());
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
    public static void main(String[] args) {
        int port = 8010;
        int pool = 10;
        Server server = new Server(pool);
        try {
            ServerSocket serverSocket = new ServerSocket(port);
            serverSocket.setSoTimeout(70000);
            System.out.println("System is listening to port : "+port);
            while (true) {
                Socket acceptedConnection = serverSocket.accept();
                server.threadPool.execute(() -> server.handleClient(acceptedConnection));
            }
        } catch (Exception e) {
            e.printStackTrace();
        } finally {
            server.threadPool.shutdown();
        }
    }
}
