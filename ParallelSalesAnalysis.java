import java.util.*;

public class ParallelSalesAnalysis {

    public static void main(String[] args) throws InterruptedException {
        System.out.println("=== СИСТЕМА ПАРАЛЛЕЛЬНОГО АНАЛИЗА ПРОДАЖ ===");
        System.out.println("Доступно процессоров: " + Runtime.getRuntime().availableProcessors());

        String[] filenames;
        if (args.length > 0) {
            filenames = args;
        } else {
            // Предустановленные тестовые CSV в той же папке
            filenames = new String[] {
                "sales_branch1.csv",
                "sales_branch2.csv",
                "sales_branch3.csv"
            };
        }

        long parallelTime = processParallel(filenames);

        System.out.println("\\n=== РЕЗУЛЬТАТЫ ===");
        System.out.println("Параллельная обработка заняла: " + parallelTime + " мс");

        // БОНУС: последовательная для сравнения (раскомментируй при желании)
        // long sequentialTime = processSequential(filenames);
        // System.out.println("Последовательная обработка заняла: " + sequentialTime + " мс");
        // double speedup = (double) sequentialTime / parallelTime;
        // System.out.printf("Ускорение: %.2fx%n", speedup);
    }

    public static long processParallel(String[] filenames) throws InterruptedException {
        long startTime = System.currentTimeMillis();

        List<FileProcessor> processors = new ArrayList<>();
        List<Thread> threads = new ArrayList<>();

        for (String f : filenames) {
            FileProcessor p = new FileProcessor(f);
            Thread t = new Thread(p, "Processor-" + f);
            processors.add(p);
            threads.add(t);
            t.start();
        }

        // wait for all threads
        for (Thread t : threads) {
            t.join();
        }

        // collect and merge statistics
        SalesStatistics finalStats = new SalesStatistics();
        boolean hadErrors = false;
        for (FileProcessor p : processors) {
            if (p.getErrorMessage() != null) {
                System.err.println("Ошибка в файле " + p.getFilename() + ": " + p.getErrorMessage());
                hadErrors = true;
            }
            SalesStatistics st = new SalesStatistics();
            for (SalesRecord r : p.getResults()) st.addRecord(r);
            finalStats.merge(st);
        }

        finalStats.printReport();

        long endTime = System.currentTimeMillis();
        return endTime - startTime;
    }

    public static long processSequential(String[] filenames) {
        long startTime = System.currentTimeMillis();
        SalesStatistics finalStats = new SalesStatistics();
        for (String f : filenames) {
            FileProcessor p = new FileProcessor(f);
            p.run(); // run in current thread
            if (p.getErrorMessage() != null) {
                System.err.println("Ошибка в файле " + p.getFilename() + ": " + p.getErrorMessage());
            }
            for (SalesRecord r : p.getResults()) finalStats.addRecord(r);
        }
        finalStats.printReport();
        long endTime = System.currentTimeMillis();
        return endTime - startTime;
    }
}
