import java.io.*;
import java.net.Socket;

public class Client {
    private static DataOutputStream dataOutputStream = null;
    private static DataInputStream dataInputStream = null;
    static Socket socket = null;

    public static void main(String[] args) {
        String sentence;
        String modifiedSentence;
        BufferedReader inFromUser = new BufferedReader(new InputStreamReader(System.in));

        try {
            socket = new Socket("localhost", 900);
            DataOutputStream outToServer = new DataOutputStream(socket.getOutputStream());
            BufferedReader inFromServer = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            while (true) {
                System.out.println("Please enter your message");
                sentence = inFromUser.readLine();
                outToServer.writeBytes(sentence + '\n');
                modifiedSentence = inFromServer.readLine();
                System.out.println("FROM SERVER: " + modifiedSentence);
                // clientSocket.close();
                dataInputStream = new DataInputStream(
                        socket.getInputStream());
                receiveFile("test2.txt");
            }

            // dataInputStream = new DataInputStream(
            // socket.getInputStream());
            // System.out.println(
            // "Sending the File to the Server");
            // sendFile(
            // "test1.txt");

            // dataInputStream.close();
            // dataInputStream.close();
        } catch (Exception e) {
            e.printStackTrace();
        }
    }

    private static void receiveFile(String fileName) throws Exception {
        int bytes = 0;
        FileOutputStream fileOutputStream = new FileOutputStream(fileName);
        dataOutputStream = new DataOutputStream(
                socket.getOutputStream());

        long size = dataInputStream.readLong();
        byte[] buffer = new byte[4 * 1024];
        while (size > 0
                && (bytes = dataInputStream.read(
                        buffer, 0,
                        (int) Math.min(buffer.length, size))) != -1) {

            fileOutputStream.write(buffer, 0, bytes);
            size -= bytes;
        }

        System.out.println("File is Received");
        fileOutputStream.close();
    }

}
