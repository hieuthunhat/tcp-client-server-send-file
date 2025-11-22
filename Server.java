import java.io.BufferedReader;
import java.io.DataOutputStream;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStreamReader;
import java.net.ServerSocket;
import java.net.Socket;

public class Server {

    private static DataOutputStream dataOutputStream = null;

    public static void main(String[] args) {
        String clientSentence;
        String capitalizedSentence;

        try (ServerSocket serverSocket = new ServerSocket(900)) {
            System.out.println(
                    "Server is Starting in Port 900");
            Socket clientSocket = serverSocket.accept();
            System.out.println("Connected");

            // luồng 1: nhận message
            BufferedReader inFromClient = new BufferedReader(new InputStreamReader(clientSocket.getInputStream()));
            DataOutputStream outToClient = new DataOutputStream(clientSocket.getOutputStream());

            while (true) {
                clientSentence = inFromClient.readLine();
                capitalizedSentence = clientSentence.toUpperCase() + "\n";
                outToClient.writeBytes(capitalizedSentence);

                dataOutputStream = new DataOutputStream(
                        clientSocket.getOutputStream());
                sendFile("test1.txt");
            }

            // dataInputStream = new DataInputStream(
            // clientSocket.getInputStream());

            // receiveFile("NewFile1.txt");

            // dataInputStream.close();
            // dataOutputStream.close();
            // clientSocket.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void sendFile(String path)
            throws Exception {
        int bytes = 0;
        File file = new File(path);
        FileInputStream fileInputStream = new FileInputStream(file);
        dataOutputStream.writeLong(file.length());
        byte[] buffer = new byte[4 * 1024];
        while ((bytes = fileInputStream.read(buffer)) != -1) {
            dataOutputStream.write(buffer, 0, bytes);
            dataOutputStream.flush();
        }
        fileInputStream.close();
    }
}
