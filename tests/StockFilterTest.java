import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

public class StockFilterTest {

    // monthsApart controls the spacing between each price record.
    private ArrayList<StockPrice> createRecords(
            String symbol, double[] prices, int monthsApart) {
        ArrayList<StockPrice> records = new ArrayList<>();
        LocalDate start = LocalDate.of(2020, 1, 1);

        for (int i = 0; i < prices.length; i++) {
            records.add(new StockPrice(
                    symbol, start.plusMonths((long) i * monthsApart), prices[i]));
        }
        return records;
    }

    @Test
    public void shortTermIncludesReturnExactlyAtMinimum() {
        Map<String, ArrayList<StockPrice>> data = new HashMap<>();
        data.put("AAA", createRecords("AAA", new double[] {100, 101, 103, 105}, 1));

        ArrayList<String> matches = StockFilter.filterShortTerm(data, 5.0, 5.0);

        assertEquals(1, matches.size());
        assertTrue(matches.contains("AAA"));
    }

    @Test
    public void shortTermRejectsHighVolatility() {
        Map<String, ArrayList<StockPrice>> data = new HashMap<>();
        data.put("AAA", createRecords("AAA", new double[] {100, 150, 80, 110}, 1));

        assertTrue(StockFilter.filterShortTerm(data, 5.0, 5.0).isEmpty());
    }

    @Test
    public void longTermAcceptsExactlyThreeYears() {
        Map<String, ArrayList<StockPrice>> data = new HashMap<>();
        double[] prices = new double[37];
        for (int i = 0; i < prices.length; i++) {
            prices[i] = 100 * Math.pow(1.01, i);
        }
        data.put("AAA", createRecords("AAA", prices, 1));

        assertTrue(StockFilter.filterLongTerm(data, 5.0, 5.0, 3).contains("AAA"));
    }

    @Test
    public void longTermRejectsThreeMonthsWhenThreeYearsRequired() {
        Map<String, ArrayList<StockPrice>> data = new HashMap<>();
        data.put("AAA", createRecords("AAA", new double[] {100, 101, 102.01, 103.0301}, 1));

        assertTrue(StockFilter.filterLongTerm(data, 5.0, 5.0, 3).isEmpty());
    }

}

