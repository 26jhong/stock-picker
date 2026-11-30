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
    public static void displayExplanations(
        Map<String, ArrayList<StockPrice>> priceRecords,
        ArrayList<String> rankedSymbols,
        String goal) {
        if(goal.equals("1")) {
            System.out.println("Ranked first using return, then lower volatility, then alphabetical order.");
            for(int i = 0; i < rankedSymbols.size(); i++) {
                String symbol = rankedSymbols.get(i);
                ArrayList<StockPrice> records = priceRecords.get(symbol);
                double recentReturn = StockStats.calculateRecentReturn(records);

                System.out.printf("%d. %s — three-month return: %.2f%%%n", i + 1, symbol, recentReturn);

                if (i == 0) {
                    System.out.println("   Ranked first using the rules above.");
                } else {
                    String previousSymbol = rankedSymbols.get(i - 1);
                    ArrayList<StockPrice> previousRecords = priceRecords.get(previousSymbol);

                    double previousReturn = StockStats.calculateRecentReturn(previousRecords);

                    if (recentReturn < previousReturn) {
                        System.out.println("   Lower recent return than " + previousSymbol + ".");
                    } else {
                        double volatility = StockStats.calculateVolatility(records);
                        double previousVolatility = StockStats.calculateVolatility(previousRecords);

                        if (volatility > previousVolatility) {
                            System.out.println("   Returns tied; " + previousSymbol + " ranked higher because of lower volatility.");
                        } else {
                            System.out.println("   Return and volatility tied; " + "alphabetical order determined placement.");
                        }
                    }
                }
            }
        }
        if(goal.equals("2")) {
            System.out.println("Ranking by annualized return, highest first:");
            for(int i = 0; i < rankedSymbols.size(); i++) {
                String symbol = rankedSymbols.get(i);
                ArrayList<StockPrice> records = priceRecords.get(symbol);
                double annualizedReturn =
                        StockStats.calculateAnnualizedReturn(records);

                System.out.printf("%d. %s — annualized return: %.2f%%%n",
                        i + 1, symbol, annualizedReturn);

                if (i == 0) {
                    System.out.println("   Ranked first using the rules above.");
                } else {
                    String previousSymbol = rankedSymbols.get(i - 1);
                    ArrayList<StockPrice> previousRecords = priceRecords.get(previousSymbol);

                    double previousReturn = StockStats.calculateAnnualizedReturn(previousRecords);

                    if (annualizedReturn < previousReturn) {
                        System.out.println("   Lower annualized return than " + previousSymbol + ".");
                    } else {
                        double volatility = StockStats.calculateVolatility(records);
                        double previousVolatility = StockStats.calculateVolatility(previousRecords);

                        if (volatility > previousVolatility) {
                            System.out.println("   Returns tied; " + previousSymbol + " ranked higher because of lower volatility.");
                        } else {
                            System.out.println("   Return and volatility tied; " + "alphabetical order determined placement.");
                        }
                    }
                }
            }
        }
    }
}
