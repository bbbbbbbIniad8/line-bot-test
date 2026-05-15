package sec.tab;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.nio.charset.StandardCharsets;
import java.net.URL;

public class GetMessage extends App {
    public static void get() throws Exception {
        String lastMessage = "";

        System.out.println("監視開始...");
        while (true) {
            URL url = new URL(gasUrl);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");

            BufferedReader br = new BufferedReader(new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8));
            String response = br.readLine();
            
            if (!response.equals(lastMessage)) {
                System.out.println(response);
                lastMessage = response;
                PostMessage.post(response);
            }
            
            br.close();
            Thread.sleep(3000);
        }
    
    }
    
}
