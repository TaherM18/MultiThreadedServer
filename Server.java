import java.io.File;
import java.io.IOException;
import java.io.PrintWriter;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.function.Consumer;

public class Server {
    private final Integer PORT = 8010;
    private final Integer TIMEOUT_MILLIS = 10000;
    private ServerSocket serverSocket = null;

    private static final String LOG_FILE_PATH = "./server_errors.log";
    private static File logFile = null;
    private static PrintWriter logWriter = null;

    private Consumer<Socket> getConsumer() {
        return (clientSocket) -> {
            try {
                PrintWriter toClient = new PrintWriter(clientSocket.getOutputStream());
                toClient.println("Hello from server");
                toClient.close();
                clientSocket.close();
            }
            catch (IOException ex) {
                System.out.println("ERROR: " + ex.getMessage());
                ex.printStackTrace(logWriter);
                logWriter.flush();
            }

        };
    }

    private void run() throws IOException {
        serverSocket = new ServerSocket(PORT);
        serverSocket.setSoTimeout(TIMEOUT_MILLIS);
        System.out.println("Server is listening on port: " + serverSocket.getLocalPort());

        while (true) {
            Socket acceptedConnection = serverSocket.accept();
            Thread thread = new Thread(() -> this.getConsumer().accept(acceptedConnection));
            thread.start();
        }
    }

    public static void main(String[] args) {
        try {
            logFile = new File(LOG_FILE_PATH);
            if (!logFile.exists()) {
                logFile.createNewFile();
            }
            logWriter = new PrintWriter(logFile);

            Server server = new Server();
            server.run();
        }
        catch (Exception ex) {
            System.out.println("ERROR: " + ex.getMessage());
            ex.printStackTrace(logWriter);
            logWriter.flush();
        }
    }
}