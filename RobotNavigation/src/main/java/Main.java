import java.util.HashMap;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;

public class Main {

    public static void main(String[] args) throws InterruptedException {
        int numberOfThreads = 1000;
        int routeLength = 100;
        String allowedChars = "RLRFR";

        ExecutorService executor = Executors.newFixedThreadPool(numberOfThreads);

        for (int i = 0; i < numberOfThreads; i++) {
            executor.submit(() -> {
                String route = RobotRouteGenerator.generateRoute(allowedChars, routeLength);
                int rCount = RouteAnalyzer.countR(route);
                RouteAnalyzer.updateFrequencyMap(rCount);
                System.out.println("Сгенерирован маршрут. Количество 'R': " + rCount);
            });
        }

        executor.shutdown();
        executor.awaitTermination(Long.MAX_VALUE, TimeUnit.NANOSECONDS);

        int mostFrequentSize = -1;
        int maxFrequency = -1;

        Map<Integer, Integer> currentFrequencies = new HashMap<>(RouteAnalyzer.sizeToFreq);

        for (Map.Entry<Integer, Integer> entry : currentFrequencies.entrySet()) {
            if (entry.getValue() > maxFrequency) {
                maxFrequency = entry.getValue();
                mostFrequentSize = entry.getKey();
            }
        }

        System.out.println("\n--- Статистика ---");
        System.out.println("Самое частое количество повторений " +
                mostFrequentSize + " (встретилось " + maxFrequency + " раз)");

        System.out.println("Другие размеры:");
        currentFrequencies.entrySet().stream()
                .sorted(Map.Entry.<Integer, Integer>comparingByKey().reversed())
                .forEach(entry -> System.out.println("- " + entry.getKey() + " (" + entry.getValue() + " раз)"));
    }
}
