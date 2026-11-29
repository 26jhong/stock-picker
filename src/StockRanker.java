import java.util.Map;
import java.util.ArrayList;

public class StockRanker {
    
    // Ranks selected stocks with a goal of holding short term
    // Uses recent return to rank them.
    public static ArrayList<String> rankShortTerm(
        Map<String, ArrayList<StockPrice>> priceRecords,
        ArrayList<String> selectedSymbols) {

        ArrayList<String> rankedSymbols = new ArrayList<>(selectedSymbols);

        for (int i = 0; i < rankedSymbols.size() - 1; i++) {
            for (int j = i + 1; j < rankedSymbols.size(); j++) {
                String firstSymbol = rankedSymbols.get(i);
                String secondSymbol = rankedSymbols.get(j);

                ArrayList<StockPrice> firstRecords = priceRecords.get(firstSymbol);
                ArrayList<StockPrice> secondRecords = priceRecords.get(secondSymbol);

                double firstReturn = StockStats.calculateRecentReturn(firstRecords);
                double secondReturn = StockStats.calculateRecentReturn(secondRecords);

                boolean shouldSwap = secondReturn > firstReturn;

                if (Double.compare(firstReturn, secondReturn) == 0) {
                    double firstVolatility = StockStats.calculateVolatility(firstRecords);
                    double secondVolatility = StockStats.calculateVolatility(secondRecords);

                    shouldSwap = secondVolatility < firstVolatility;

                    if (Double.compare(firstVolatility, secondVolatility) == 0) {
                        shouldSwap = secondSymbol.compareTo(firstSymbol) < 0;
                    }
                }
                if (shouldSwap) {
                    rankedSymbols.set(i, secondSymbol);
                    rankedSymbols.set(j, firstSymbol);
                }
            }
        }
        return rankedSymbols;
    }
    // Ranks selected stocks with goal of holding long term.
    // Uses votalitity and annualized return to rank them.
    public static ArrayList<String> rankLongTerm(
        Map<String, ArrayList<StockPrice>> priceRecords,
        ArrayList<String> selectedSymbols) {

        ArrayList<String> rankedSymbols = new ArrayList<>(selectedSymbols);

        for (int i = 0; i < rankedSymbols.size() - 1; i++) {
            for (int j = i + 1; j < rankedSymbols.size(); j++) {
                String firstSymbol = rankedSymbols.get(i);
                String secondSymbol = rankedSymbols.get(j);

                ArrayList<StockPrice> firstRecords = priceRecords.get(firstSymbol);
                ArrayList<StockPrice> secondRecords = priceRecords.get(secondSymbol);

                double firstReturn = StockStats.calculateAnnualizedReturn(firstRecords);
                double secondReturn = StockStats.calculateAnnualizedReturn(secondRecords);

                boolean shouldSwap = secondReturn > firstReturn;

                if (Double.compare(firstReturn, secondReturn) == 0) {
                    double firstVolatility = StockStats.calculateVolatility(firstRecords);
                    double secondVolatility = StockStats.calculateVolatility(secondRecords);

                    shouldSwap = secondVolatility < firstVolatility;

                    if (Double.compare(firstVolatility, secondVolatility) == 0) {
                        shouldSwap = secondSymbol.compareTo(firstSymbol) < 0;
                    }
                }
                if (shouldSwap) {
                    rankedSymbols.set(i, secondSymbol);
                    rankedSymbols.set(j, firstSymbol);
                }
            }
        }
        return rankedSymbols;
    }

}
