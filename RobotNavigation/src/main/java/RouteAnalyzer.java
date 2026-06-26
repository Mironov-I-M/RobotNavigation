import java.util.HashMap;
import java.util.Map;

public class RouteAnalyzer {

        public static final Map<Integer, Integer> sizeToFreq = new HashMap<>();

        static int countR(String route) {
            int count = 0;
            for (char c : route.toCharArray()) {
                if (c == 'R') {
                    count++;
                }
            }
            return count;
        }
        public static void updateFrequencyMap(int rCount) {

            synchronized (sizeToFreq) {
                sizeToFreq.put(rCount, sizeToFreq.getOrDefault(rCount, 0) + 1);
            }
        }
    }
