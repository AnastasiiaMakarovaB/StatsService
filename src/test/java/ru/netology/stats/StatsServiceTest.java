package ru.netology.stats;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class StatsServiceTest {

    long[] sales = {8, 15, 13, 15, 17, 20, 19, 20, 7, 14, 14, 18};

    @Test
    public void shouldCalculateSum() {
        StatsService service = new StatsService();

        long expected = 180;
        long actual = service.sum(sales);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldCalculateAverage() {
        StatsService service = new StatsService();

        long expected = 15;
        long actual = service.average(sales);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldFindMaxMonth() {
        StatsService service = new StatsService();

        int expected = 8;
        int actual = service.maxSales(sales);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldFindMinMonth() {
        StatsService service = new StatsService();

        int expected = 9;
        int actual = service.minSales(sales);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldCountBelowAverage() {
        StatsService service = new StatsService();

        int expected = 5;
        int actual = service.countBelowAverage(sales);

        assertEquals(expected, actual);
    }

    @Test
    public void shouldCountAboveAverage() {
        StatsService service = new StatsService();

        int expected = 5;
        int actual = service.countAboveAverage(sales);

        assertEquals(expected, actual);
    }
}