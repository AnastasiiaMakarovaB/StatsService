package ru.netology.stats;

public class StatsService {

    // 1. Сумма всех продаж
    public long sum(long[] sales) {
        long total = 0;

        for (long sale : sales) {
            total += sale;
        }

        return total;
    }

    // 2. Средняя сумма продаж
    public long average(long[] sales) {
        return sum(sales) / sales.length;
    }

    // 3. Месяц максимальных продаж (последний)
    public int maxSales(long[] sales) {
        int maxMonth = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] >= sales[maxMonth]) {
                maxMonth = i;
            }
        }

        return maxMonth + 1;
    }

    // 4. Месяц минимальных продаж (последний)
    public int minSales(long[] sales) {
        int minMonth = 0;

        for (int i = 0; i < sales.length; i++) {
            if (sales[i] <= sales[minMonth]) {
                minMonth = i;
            }
        }

        return minMonth + 1;
    }

    // 5. Количество месяцев ниже среднего
    public int countBelowAverage(long[] sales) {
        long avg = average(sales);
        int count = 0;

        for (long sale : sales) {
            if (sale < avg) {
                count++;
            }
        }

        return count;
    }

    // 6. Количество месяцев выше среднего
    public int countAboveAverage(long[] sales) {
        long avg = average(sales);
        int count = 0;

        for (long sale : sales) {
            if (sale > avg) {
                count++;
            }
        }

        return count;
    }
}