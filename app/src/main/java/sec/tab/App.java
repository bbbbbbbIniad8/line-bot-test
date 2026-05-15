package sec.tab;

import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

import io.github.cdimascio.dotenv.Dotenv;

public class App {
    final static Dotenv dotenv = Dotenv.load();
    public static void main(String[] args) {
        String accessToken = dotenv.get("TOKEN");
        String userId = dotenv.get("ID");
        String messageText = "PCのJavaプログラムから送信されました";

        try {
            // LINE Messaging API のプッシュ通知エンドポイント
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

            // 送信実行
            try (OutputStream os = conn.getOutputStream()) {
                byte[] input = jsonPayload.getBytes(StandardCharsets.UTF_8);
                os.write(input, 0, input.length);
            }

            // 結果の確認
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
    }
}