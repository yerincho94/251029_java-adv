import java.io.IOException;
import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.nio.file.Path;

public class Ex06_FileDownload {
    public static void main(String[] args) {
        String url = "https://raw.githubusercontent.com/kimjava911/251029_java_adv/refs/heads/main/secret.txt";

        HttpClient client = HttpClient.newHttpClient(); // client를 통해서 해당 파일 다운로드가 목표
        HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create(url))
                .build(); // 요청 객체 생성완

        Path destination = Path.of("secret.txt");
        try {
            HttpResponse<Path> response = client.send(request, HttpResponse.BodyHandlers.ofFile(destination));
            System.out.println("파일 다운로드 완료 : " + response.body());
        } catch (Exception e) {
            e.printStackTrace();
        }

        // 이미지 다운로드 하기
        String imgUrl = "https://plus.unsplash.com/premium_photo-1761242942212-fe6c4f6fc133?ixlib=rb-4.1.0&ixid=M3wxMjA3fDB8MHxwaG90by1wYWdlfHx8fGVufDB8fHx8fA%3D%3D&auto=format&fit=crop&q=80&w=990";

        HttpRequest imgRequest = HttpRequest.newBuilder()
                .uri(URI.create(imgUrl))
                .build(); // 요청 객체 생성완

        Path imgDestination = Path.of("image.png");
        try {
            HttpResponse<Path> response = client.send(imgRequest, HttpResponse.BodyHandlers.ofFile(imgDestination));
            System.out.println("이미지 다운로드 완료 : " + response.body());
        } catch (Exception e) {
            e.printStackTrace();
        }

    }
}
