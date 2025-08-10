package support;

import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.URL;

public class AppiumServerUtil {

    public static boolean isAppiumServerRunning(String serverUrl) {
        try {
            URL url = new URL(serverUrl + "/status");
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setConnectTimeout(2000);
            conn.connect();
            return conn.getResponseCode() == 200;
        } catch (IOException e) {
            return false;
        }
    }
}
