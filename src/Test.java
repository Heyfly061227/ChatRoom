import cn.hutool.core.io.FileUtil;

public class Test {
    public static void main(String[] args) {
        //String path = "C:\\Users\\Administrator\\IdeaProjects\\ChatRoom\\src\\userinfo.txt";
       // FileUtil.touch("C:\\Users\\Administrator\\IdeaProjects\\ChatRoom\\src\\userinfo.txt");

        new UserService();

        int result = UserService.checkLogin("zhangsan","1234");
        System.out.println(result);
    }
}