import java.io.File;
import java.io.FileWriter;
import java.io.IOException;

// 파일
public class Ex04_file {
    public static void main(String[] args) {
        // 객체로 만드는 것 만드으로는 파일이 생성되는 것이 아니다.
        File file = new File("file.txt");
        // FileWriter writer = null;
        try (FileWriter writer = new FileWriter(file)) { //try-with-resources -> 다 사용하고 나서 자동으로 close해줌.
            if(file.createNewFile()) { // 파일 만들기
                System.out.println("파일이 생성되었음");
            } else {
                System.out.println("파일이 생성되지 않았음");
            }
            // FileWriter writer = new FileWriter(file);
            // writer = new FileWriter(file);
            // writer.write("안녕하세요 반갑습니다!!");
             writer.write("안녕하세요 머시기모시기1"); // 기존 작성한거에 덮어씌움
            // writer.close();

        } catch (IOException e) { // IOException -> In/Out
            e.printStackTrace();
        } finally {
            /*if(writer != null) {
                try {
                    writer.close();
                } catch (IOException e) {
                    throw new RuntimeException(e);
                }
            }*/
        }
    }
}
