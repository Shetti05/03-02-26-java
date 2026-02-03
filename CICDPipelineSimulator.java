import java.util.Random;

public class CICDPipelineSimulator {

    static Random random = new Random();

    static boolean stage(String name) throws InterruptedException {
        System.out.println("▶ " + name + " started...");
        Thread.sleep(2000);

        boolean success = random.nextBoolean();
        if (success) {
            System.out.println("✅ " + name + " successful!");
            return true;
        } else {
            System.out.println("❌ " + name + " failed!");
            return false;
        }
    }

    public static void main(String[] args) throws InterruptedException {
        String[] stages = {"Build", "Test", "Deploy"};

        for (String s : stages) {
            if (!stage(s)) {
                System.out.println("🚨 Pipeline stopped");
                return;
            }
        }
        System.out.println("🎉 Pipeline completed successfully!");
    }
}
