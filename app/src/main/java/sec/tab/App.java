package sec.tab;

import io.github.cdimascio.dotenv.Dotenv;

public class App{
    final static Dotenv dotenv = Dotenv.load();
    final static String accessToken = dotenv.get("TOKEN");
    final static String userId = dotenv.get("ID");
    static String messageText = "PCのJavaプログラムから送信されました";
    final static String gasUrl = dotenv.get("URL");
    public static void main(String[] args) throws Exception {
        PostMessage.post(messageText);
        GetMessage.get();
    }
}