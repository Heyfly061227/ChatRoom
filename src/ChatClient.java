import java.io.*;
import java.net.Socket;
import java.util.Scanner;

public class ChatClient {
    public static void main(String[] args) throws IOException {
        Socket socket = new Socket("127.0.0.1", 8888);
        BufferedWriter bw = new BufferedWriter(new OutputStreamWriter(socket.getOutputStream()));
        BufferedReader br = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        Scanner sc = new Scanner(System.in);
        //循环登录注册1
        while (true) {
            System.out.println("\n=====极简聊天室=====");
            System.out.println("1.登录  2.注册");
            System.out.println("请输入选择");
            String choice = sc.nextLine();
            //无论是登录还是注册都要走里面的代码
            if ("1".equals(choice) || "2".equals(choice)) {
                System.out.println("----欢迎登录----");
                System.out.println("请输入账号");
                String username = sc.nextLine();
                System.out.println("请输入密码");
                String password = sc.nextLine();

                //将信息传递给服务器
                bw.write(choice + "\n");
                bw.write(username + "=" + password + "\n");
                bw.flush();

                //等待服务器传话
                //服务器会把判断结果传递过来
                String result = br.readLine();

                if ("1".equals(choice)) {
                    //处理登录反馈
                    if ("1".equals(result)) {
                        System.out.println("[xt]登录成功，欢迎进入+" + username);
                        break;
                    } else if ("2".equals(result)) {
                        System.out.println("[xt]用户不存在，请注册");
                    } else if ("3".equals(result)) {
                        System.out.println("[xt]密码错误，请重新登录");
                    }
                } else if ("2".equals(choice)) {
                    //处理注册
                    if ("true".equals(result)) {
                        System.out.println("注册成功");
                    } else {
                        System.out.println("注册失败");
                    }
                } else {
                    System.out.println("输入正确的选项");
                }


            }
        }


        //登录成功，开启多线程
        // 1. 开启接收消息的"分身"线程
        new Thread(() -> {
            try {
                String msg;
                // br 会一直等服务器发消息过来
                while ((msg = br.readLine()) != null) {
                    // 收到消息，直接甩在屏幕上
                    System.out.println("\n" + msg);
                    System.out.print("我："); // 打印提示符，不影响打字
                }
            } catch (IOException e) {
                System.out.println("聊天通道已关闭");
            }
        }).start();

        // 2. 主线程负责发送消息
        System.out.println(">>> 验证通过！请输入聊天内容（回车发送）：");
        while (true) {
            String myMsg = sc.nextLine(); // 停在这里等用户输入
            if ("exit".equals(myMsg)) {
                System.out.println("正在退出...");
                try {
                    socket.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
                System.out.println("已退出聊天室");
                break;
            }
            bw.write(myMsg + "\n"); // 把你的话扔给服务器
            bw.flush();
        }


    }


}