import java.io.*;
import java.net.Socket;
import java.util.Arrays;

public class ServerReaderThread extends Thread{
    private Socket socket;
    public ServerReaderThread(Socket socket){
        this.socket = socket;
    }

    String currentUser = "";

    @Override
    public void run(){
        try {

            //读取1，2菜单选项
            BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));
            BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));

            boolean loginSuccess = false;

            //循环登录
            while(!loginSuccess){
                //读取1，2菜单选项
                String choice = br.readLine();
                if(choice == null){
                    return;
                }

                //读取客户端发送的数据
                //读取账号密码
                String info= br.readLine();
                String user = info.split("=")[0];
                String password = info.split("=")[1];

                //登录校验
                if("1".equals(choice)){
                    //登录成功
                    int result = UserService.checkLogin(user,password);
                    bw.write(result + "\n");
                    bw.flush();

                    if(result == 1){
                        loginSuccess = true;
                        currentUser = user;
                    }
                }else{
                    //注册
                    String ok = UserService.register(user,password);

                    bw.write(ok + "\n");
                    bw.flush();
                }
            }

            //登录成功,加入聊天室
            ChatServer.onlineSocket.add(socket);

            //聊天转发阶段
            String msg;
            while((msg = br.readLine()) != null){
                System.out.println("收到信息并转发：" + msg);

                for (Socket s : ChatServer.onlineSocket) {
                    BufferedWriter writer = new BufferedWriter(new OutputStreamWriter(s.getOutputStream()));
                    writer.write(currentUser + "说：" + msg + "\n");
                    //刷新
                    writer.flush();
                }
            }

        } catch (IOException e) {
            ChatServer.onlineSocket.remove(socket);
        }
    }

}


