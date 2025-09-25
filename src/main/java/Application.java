import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.ArrayList;
import java.util.List;

public class Application {

    private static final int COUNT = 10;
    private static final String PROFILE_URL = "http://3.39.238.155:80/api/v1/members/profile";
    private static final String SEARCH_URL = "http://3.39.238.155:80/api/v1/discussions/search?keyword=테스트";
    private static final String ACTIVE_URL = "http://3.39.238.155:80/api/v1/discussions/active?period=30&size=50";
    private static final String ACCESS_TOKEN = "Bearer eyJhbGciOiJIUzI1NiJ9.eyJzdWIiOiI1NzEyIiwicm9sZSI6IlVTRVIiLCJleHAiOjE3NTg3NjI0NjV9.IgjeUucZxW8k6ufA56S3lP7DUfZOIwbdnr3hIMiNWNI";

    public static void main(String[] args) throws Exception {
        List<Long> elapsedTimes = new ArrayList<>();
        System.out.println("--------------start--------------");
        for (int i = 0; i <= COUNT; i++) {
            long start = System.currentTimeMillis();
            nicknameAPI(i);
//            searchAPI();
//            activeApi();
            long end = System.currentTimeMillis();
            elapsedTimes.add(end - start);
            System.out.println(end - start);
        }

        elapsedTimes.removeFirst();

        StatsCalculator.calculateStats(elapsedTimes);
    }

    public static String nicknameAPI(int num) throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        String requestBody;
        String nickname = "abcd" + num;
        requestBody = "{\"nickname\":\"" + nickname + "\",\"profileMessage\":\"수정된상태메시지\"}";

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(PROFILE_URL))
                .header("Authorization", ACCESS_TOKEN)
                .header("Content-Type", "application/json")
                .POST(HttpRequest.BodyPublishers.ofString(requestBody))
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }


    public static String searchAPI() throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(SEARCH_URL))
                .header("Authorization", ACCESS_TOKEN)
                .header("Content-Type", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

    public static String activeApi() throws Exception {
        HttpClient client = HttpClient.newHttpClient();

        HttpRequest request = HttpRequest.newBuilder()
                .uri(new URI(ACTIVE_URL))
                .header("Authorization", ACCESS_TOKEN)
                .header("Content-Type", "application/json")
                .GET()
                .build();

        HttpResponse<String> response = client.send(request, HttpResponse.BodyHandlers.ofString());
        return response.body();
    }

}
