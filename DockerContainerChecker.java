import java.io.BufferedReader;
import java.io.InputStreamReader;

public class DockerContainerChecker {

    public static void main(String[] args) {
        try {
            ProcessBuilder pb = new ProcessBuilder("docker", "ps");
            Process process = pb.start();

            BufferedReader reader =
                    new BufferedReader(new InputStreamReader(process.getInputStream()));

            String line;
            System.out.println("🚀 Running Docker Containers");
            System.out.println("-----------------------------");

            while ((line = reader.readLine()) != null) {
                System.out.println(line);
            }

        } catch (Exception e) {
            System.out.println("❌ Docker not installed or not running");
        }
    }
}
