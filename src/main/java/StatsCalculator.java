import java.util.*;

public class StatsCalculator {

    public static void calculateStats(List<Long> elapsedTimes) {
        if (elapsedTimes == null || elapsedTimes.isEmpty()) {
            System.out.println("No data available");
            return;
        }

        // 평균 계산
        double average = elapsedTimes.stream()
                .mapToLong(Long::longValue)
                .average()
                .orElse(0);

        // 중앙값 계산
        List<Long> sorted = new ArrayList<>(elapsedTimes);
        Collections.sort(sorted);
        double median;
        int size = sorted.size();
        if (size % 2 == 0) {
            median = (sorted.get(size / 2 - 1) + sorted.get(size / 2)) / 2.0;
        } else {
            median = sorted.get(size / 2);
        }

        // p95 계산
        double p95 = calculatePercentile(sorted, 95);

        System.out.printf("Average: %.2f ms\n", average);
        System.out.printf("Median: %.2f ms\n", median);
        System.out.printf("P95: %.2f ms\n", p95);
    }

    private static double calculatePercentile(List<Long> sortedList, double percentile) {
        if (sortedList.isEmpty()) return 0;
        int index = (int) Math.ceil(percentile / 100.0 * sortedList.size()) - 1;
        index = Math.min(Math.max(index, 0), sortedList.size() - 1);
        return sortedList.get(index);
    }
}
