package sec.tab;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import io.github.cdimascio.dotenv.Dotenv;

public class PostMessage extends App{
    final static Dotenv dotenv = Dotenv.load();
    
    public static void post(String message) throws Exception {
        String messageText = message;

        try {
            URL url = new URL("https://api.line.me/v2/bot/message/push");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();

            conn.setRequestMethod("POST");
            conn.setRequestProperty("Content-Type", "application/json; charset=UTF-8");
            conn.setRequestProperty("Authorization", "Bearer " + accessToken);
            conn.setDoOutput(true);

            String jsonPayload = "{"
                    + "\"to\":\"" + userId + "\","
                    + "\"messages\":[{"
                    + "\"type\":\"text\","
                    + "\"text\":\"" + messageText + "\""
                    + "}]"
                    + "}";

            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonPayload.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            int responseCode = conn.getResponseCode();
            if (responseCode == HttpURLConnection.HTTP_OK) {
                System.out.println("成功: LINEにメッセージを送信しました。");
            } else {
                System.out.println("失敗: エラーコード " + responseCode);
            }

            conn.disconnect();

        } catch (Exception e) {
            e.printStackTrace();
        }
        return;
    }
    
}