import dsa.SortAndSearchDemo;

public class BenchmarkRunner {
    public static void main(String[] args) {
        int[] sizes = {100, 1_000, 10_000, 50_000};
        System.out.println("OS: " + System.getProperty("os.name") + " | Java: " + System.getProperty("java.version"));
        System.out.println("Available processors: " + Runtime.getRuntime().availableProcessors());
        System.out.println("---------------------------------------------------------------------------");
        for (int n : sizes) {
            SortAndSearchDemo.compareTimeAndMemory(n);
        }
    }
}