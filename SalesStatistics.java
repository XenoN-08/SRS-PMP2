import java.util.*;
import java.util.stream.Collectors;

public class SalesStatistics {
    private int totalRecords;
    private double totalRevenue;
    private Map<String, Integer> productQuantities;
    private Map<String, Double> productRevenues;

    public SalesStatistics() {
        this.totalRecords = 0;
        this.totalRevenue = 0.0;
        this.productQuantities = new HashMap<>();
        this.productRevenues = new HashMap<>();
    }

    public void addRecord(SalesRecord record) {
        totalRecords += 1;
        double amount = record.getTotalAmount();
        totalRevenue += amount;
        productQuantities.merge(record.getProductName(), record.getQuantity(), Integer::sum);
        productRevenues.merge(record.getProductName(), amount, Double::sum);
    }

    public void merge(SalesStatistics other) {
        this.totalRecords += other.totalRecords;
        this.totalRevenue += other.totalRevenue;
        other.productQuantities.forEach((product, qty) ->
            this.productQuantities.merge(product, qty, Integer::sum)
        );
        other.productRevenues.forEach((product, rev) ->
            this.productRevenues.merge(product, rev, Double::sum)
        );
    }

    public void printReport() {
        System.out.println("\\n=== ОТЧЕТ ПО ПРОДАЖАМ ===");
        System.out.println("Всего записей обработано: " + totalRecords);
        System.out.printf("Общая выручка: %.2f тг%n", totalRevenue);

        System.out.println("\\n--- Топ 5 товаров по количеству ---");
        List<Map.Entry<String,Integer>> topQty = productQuantities.entrySet().stream()
            .sorted(Map.Entry.<String,Integer>comparingByValue().reversed())
            .limit(5)
            .collect(Collectors.toList());
        int rank = 1;
        for (Map.Entry<String,Integer> e : topQty) {
            System.out.printf("%d. %s: %d шт.%n", rank++, e.getKey(), e.getValue());
        }
        if (topQty.isEmpty()) System.out.println("Нет данных.");

        System.out.println("\\n--- Топ 5 товаров по выручке ---");
        List<Map.Entry<String,Double>> topRev = productRevenues.entrySet().stream()
            .sorted(Map.Entry.<String,Double>comparingByValue().reversed())
            .limit(5)
            .collect(Collectors.toList());
        rank = 1;
        for (Map.Entry<String,Double> e : topRev) {
            System.out.printf("%d. %s: %.2f тг%n", rank++, e.getKey(), e.getValue());
        }
        if (topRev.isEmpty()) System.out.println("Нет данных.");
    }

    public int getTotalRecords() { return totalRecords; }
    public double getTotalRevenue() { return totalRevenue; }
}
