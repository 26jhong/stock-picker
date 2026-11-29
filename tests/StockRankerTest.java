import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import org.junit.jupiter.api.Test;

public class StockRankerTest {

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
    public void shortTermRanksHigherReturnFirstWithoutChangingInput() {
        Map<String, ArrayList<StockPrice>> data = new HashMap<>();
        data.put("SLOW", createRecords("SLOW", new double[] {100, 101, 102, 103}, 1));
        data.put("FAST", createRecords("FAST", new double[] {100, 110, 120, 130}, 1));
        ArrayList<String> selected = new ArrayList<>();
        selected.add("SLOW");
        selected.add("FAST");

        ArrayList<String> ranked = StockRanker.rankShortTerm(data, selected);

        assertEquals("FAST", ranked.get(0));
        assertEquals("SLOW", ranked.get(1));
        assertEquals("SLOW", selected.get(0));
        assertEquals("FAST", selected.get(1));
    }

    @Test
    public void longTermRanksHigherAnnualizedReturnFirst() {
        Map<String, ArrayList<StockPrice>> data = new HashMap<>();
        data.put("SLOW", createRecords("SLOW", new double[] {100, 105, 110}, 12));
        data.put("FAST", createRecords("FAST", new double[] {100, 110, 121}, 12));
        ArrayList<String> selected = new ArrayList<>();
        selected.add("SLOW");
        selected.add("FAST");

        ArrayList<String> ranked = StockRanker.rankLongTerm(data, selected);

        assertEquals("FAST", ranked.get(0));
        assertEquals("SLOW", ranked.get(1));
    }

    @Test
    public void tiedReturnsPreferLowerVolatility() {
        Map<String, ArrayList<StockPrice>> data = new HashMap<>();
        data.put("ROUGH", createRecords("ROUGH", new double[] {100, 150, 80, 110}, 1));
        data.put("SMOOTH", createRecords("SMOOTH", new double[] {100, 103, 106, 110}, 1));
        ArrayList<String> selected = new ArrayList<>();
        selected.add("ROUGH");
        selected.add("SMOOTH");

        assertEquals("SMOOTH", StockRanker.rankShortTerm(data, selected).get(0));
    }

    @Test
    public void exactTiesUseAlphabeticalOrder() {
        Map<String, ArrayList<StockPrice>> data = new HashMap<>();
        double[] prices = {100, 103, 106, 110};
        data.put("BBB", createRecords("BBB", prices, 1));
        data.put("AAA", createRecords("AAA", prices, 1));
        ArrayList<String> selected = new ArrayList<>();
        selected.add("BBB");
        selected.add("AAA");

        assertEquals("AAA", StockRanker.rankShortTerm(data, selected).get(0));
    }

}

