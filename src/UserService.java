import java.io.*;
import java.util.HashMap;
import java.util.Map;

public class UserService {
    private static Map<String,String> usermap = new HashMap<>();
    private static final String FILE_PATH = "C:\\Users\\Administrator\\IdeaProjects\\ChatRoom\\src\\userinfo.txt";

    static {

        try {
            loadUsers();//类加载时先读取本地文件
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

    }


    //读取本地文件数据
    private static void loadUsers() throws IOException {
        try {
            BufferedReader br = new BufferedReader(new FileReader("C:\\Users\\Administrator\\IdeaProjects\\ChatRoom\\src\\userinfo.txt"));

            String line;
            while((line = br.readLine()) != null){
                if(line.contains("=")){
                    String[] parts = line.split("=");
                    usermap.put(parts[0],parts[1]);
                }
            }
        } catch (FileNotFoundException e) {
            System.out.println("用户信息加载失败");
        }
    }


    public static int checkLogin(String username,String keyword){
        if(!usermap.containsKey(username)){
            return 2;//用户不存在
        }

        //若用户存在
        String realPassword = usermap.get(username);

        if(realPassword != null && realPassword.equals(keyword)){
            return 1;//登录成功
        }else{
            return 3;//密码错误
        }
    }

    public static boolean validFormat(String username,String password){

        boolean userMatch = username.matches("^[a-zA-Z0-9_]{4,16}$");
        boolean passwordMatch = password.matches("^(?=.*[A-Za-z])(?=.*\\d)[A-Za-z\\d]{6,18}$");

        return userMatch&&passwordMatch;
    }


    public static String register(String username, String password) {
        if(!validFormat(username, password)){
            return "false";
        }
        if(usermap.containsKey(username)){
            System.out.println("账号已存在");
            return "false";
        }

        //符合规定则写入文件
        try {
            BufferedWriter bw = new BufferedWriter(new FileWriter(FILE_PATH,true));//续写开关，不会覆盖文件
            String line = username + "=" + password;
            bw.write(line);
            //换行
            bw.newLine();
            bw.flush();

            //同步map
            usermap.put(username,password);
            return "true";

        } catch (IOException e) {
            e.printStackTrace();
            return "false";
        }
    }
}
