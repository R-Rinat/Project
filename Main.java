import java.io.File;
import java.io.FileInputStream;
import java.io.OutputStream;
import java.net.ServerSocket;
import java.net.Socket;

public class Main {

    public static void main(String[] args) throws Exception {

        ServerSocket serverSocket = new ServerSocket(8080);
        System.out.println("Сервер запущен на порту 8080");

        while (true) {
            Socket socket = serverSocket.accept();
            OutputStream out = socket.getOutputStream();

            File file = new File("index.html");
            FileInputStream fis = new FileInputStream(file);

            byte[] body = new byte[(int) file.length()];
            fis.read(body);
            fis.close();

            String headers =
                    "HTTP/1.1 200 OK\r\n" +
                    "Content-Type: text/html; charset=UTF-8\r\n" +
                    "Content-Length: " + body.length + "\r\n" +
                    "\r\n";

            out.write(headers.getBytes("UTF-8"));
            out.write(body);
            out.flush();

            socket.close();
        }
    }
}
