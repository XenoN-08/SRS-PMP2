ParallelSalesAnalysis - готовый проект для СРС1 (многопоточная обработка данных)

Содержимое архива:
- SalesRecord.java
- FileProcessor.java
- SalesStatistics.java
- ParallelSalesAnalysis.java
- sales_branch1.csv, sales_branch2.csv, sales_branch3.csv (примерные тесты)
- DOC.md (краткая документация 300-400 слов)

Компиляция и запуск (в каталоге с файлами .java):
javac *.java
java ParallelSalesAnalysis            # использует sales_branch1.csv..3 по умолчанию
# или явно передать файлы:
java ParallelSalesAnalysis file1.csv file2.csv file3.csv

Файлы CSV должны иметь формат (заголовок + строки):
ProductID,ProductName,Quantity,Price,Date
101,Laptop,5,85000.00,2025-10-01

