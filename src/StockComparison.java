import java.util.Map;
import java.util.ArrayList;

public class StockComparison {
    public static void displayComparison(
            Map<String, ArrayList<StockPrice>> priceRecords,
            ArrayList<String> selectedSymbols) {

        String[] labels = {
            "Total return (%)",
            "Annualized return (%)",
            "Monthly volatility (%)",
            "Three-month return (%)"
        };

        double[][] results = new double[4][selectedSymbols.size()];

        for (int i = 0; i < selectedSymbols.size(); i++) {
            String symbol = selectedSymbols.get(i);
            ArrayList<StockPrice> records = priceRecords.get(symbol);

            results[0][i] = StockStats.calculateTotalReturn(records);
            results[1][i] = StockStats.calculateAnnualizedReturn(records);
            results[2][i] = StockStats.calculateVolatility(records);
            results[3][i] = StockStats.calculateRecentReturn(records);
        }

        // Print column headings.
        System.out.printf("%-26s", "Metric");

        for (String symbol : selectedSymbols) {
            System.out.printf("%14s", symbol);
        }

        System.out.println();

        // Print one row for each metric.
        for (int row = 0; row < labels.length; row++) {
            System.out.printf("%-26s", labels[row]);

            for (int col = 0; col < selectedSymbols.size(); col++) {
                System.out.printf("%14.2f", results[row][col]);
            }

            System.out.println();
        }
    }
}