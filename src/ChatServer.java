import java.io.IOException;
import java.net.ServerSocket;
import java.net.Socket;
import java.util.Vector;

public class ChatServer {
    public static Vector<Socket> onlineSocket = new Vector<>();

    public static void main(String[] args) throws IOException {
        //创建监听端口
        ServerSocket serverSocket = new ServerSocket(8888);

        while(true){
            Socket socket = serverSocket.accept();
            System.out.println(socket.getRemoteSocketAddress() + "进入");
            //进来一个创建一个线程
            new ServerReaderThread(socket).start();
        }
    }

}
