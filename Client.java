import java.io.BufferedReader;
import java.io.File;
import java.io.IOError;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.PrintWriter;
import java.net.Socket;

public class Client {

    private static final String LOG_FILE_PATH = "./client_errors.log";
    private static final String HOST = "localhost";
    private static Integer PORT = 8010;
    private static File logFile = null;
    private static PrintWriter logWriter = null;

    private Runnable getRunnable() {
        return new Runnable() {
            @Override
            public void run() {
                try {
                    Socket socket = new Socket(HOST, PORT);
                    PrintWriter toServer = new PrintWriter(socket.getOutputStream());
                    BufferedReader fromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
                    String line = fromServer.readLine();
                    System.out.println("Response from Server: " + line);
                } catch (Exception ex) {
                    System.out.println("ERROR: "+ex.getMessage());
                }
            }
        };
    }

    private void run() {
        for (int i = 0; i < 100; i++) {
            Thread thread = new Thread(this.getRunnable());
            thread.start();
        }
    }

    public static void main(String[] args) {
        logFile = new File(LOG_FILE_PATH);
            
        try {
            if (!logFile.exists()) {
                logFile.createNewFile();
            }
            logWriter = new PrintWriter(logFile);

            Client client = new Client();
            client.run();
            
        } catch (Exception ex) {
            ex.printStackTrace(logWriter);
            logWriter.flush();
        }
    }    
}
