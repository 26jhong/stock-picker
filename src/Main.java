import java.io.File;
import java.io.FileNotFoundException;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        String filePath = "data/real_stocks.csv";

        Map<String, ArrayList<StockPrice>> priceRecords = new HashMap<>();
        
        // Adding all the stocks from the csv file into hashmap by
        // by turning each row into a StockPrice item.
        try (Scanner reader = new Scanner(new File(filePath))) {
            if (!reader.hasNextLine()) {
                System.out.println("The CSV file is empty.");
                return;
            } 

            reader.nextLine(); // This skips Symbol, Date, Close labels;

            while(reader.hasNextLine()) {
                String line = reader.nextLine();
                String[] variables = line.split(",");
                String symbol = variables[0];
                LocalDate date = LocalDate.parse(variables[1]);
                Double close = Double.parseDouble(variables[2]);
                StockPrice record = new StockPrice(symbol, date, close);
                if (!priceRecords.containsKey(symbol)) {
                    priceRecords.put(symbol, new ArrayList<>());
                }
                priceRecords.get(symbol).add(record);
            }
        } catch (FileNotFoundException e) {
            System.out.println("Could not find: " + filePath);
            return;
        }

        // Ordering the stockprice items into newest to oldest.
        for (ArrayList<StockPrice> records : priceRecords.values()) {
            records.sort(Comparator.comparing(StockPrice::getDate));
        }

        Scanner input = new Scanner(System.in);

        // Interactive menu
        while(true) {
            ArrayList<String> eligibleSymbols;
            System.out.println("What is your goal:"); 
            System.out.println("1. Short Term");
            System.out.println("2. Long Term");
            System.out.println("0. Exit");
            String goal = input.nextLine();
            if(goal.equals("1")) {

                double minimumRecentReturn = readDouble(input, "Enter the minimum recent return");

                double maximumVolatility = readRiskTolerance(input);

                eligibleSymbols = StockFilter.filterShortTerm(priceRecords, minimumRecentReturn, maximumVolatility);
            } else if(goal.equals("2")) {

                double minimumAnnualizedReturn = readDouble(input, "Enter minimum annualized return");

                double maximumVolatility = readRiskTolerance(input);

                int minimumYears = readPositiveInt(input, "Enter minimum year");

                eligibleSymbols = StockFilter.filterLongTerm(
                                            priceRecords, 
                                            minimumAnnualizedReturn, 
                                            maximumVolatility, 
                                            minimumYears);

            } else if(goal.equals("0")) {
                break;
            } else {
                System.out.println("Invalid Input");
                continue;
            }
            


            if (eligibleSymbols.size() < 2) {
                System.out.println("At least two matching stocks are needed to compare.");
                continue;
            }

            System.out.println("Available stocks: " + eligibleSymbols);

            ArrayList<String> selectedSymbols;

            while (true) {
                System.out.println("Choose at least two stocks, separated by commas:");
                String comparedStocks = input.nextLine();
                String[] enteredSymbols = comparedStocks.split(",", -1);
                selectedSymbols = new ArrayList<>();
                boolean validSelection = true;
                for (String enteredSymbol : enteredSymbols) {
                    String symbol = enteredSymbol.trim().toUpperCase();
                    if (!eligibleSymbols.contains(symbol)) {
                        System.out.println("Unavailable stock: " + symbol);
                        validSelection = false;
                        break;
                    }
                    if (selectedSymbols.contains(symbol)) {
                        System.out.println("Duplicate stock: " + symbol);
                        validSelection = false;
                        break;
                    }
                    selectedSymbols.add(symbol);
                }
                if (!validSelection) {
                    continue;
                }
                if (selectedSymbols.size() < 2) {
                    System.out.println("Please choose at least two different stocks.");
                    continue;
                }
                break;
            }
            ArrayList<String> rankedSymbols;
            if (goal.equals("1")) {
                rankedSymbols = StockRanker.rankShortTerm(priceRecords, selectedSymbols);
            } else {
                rankedSymbols = StockRanker.rankLongTerm(priceRecords, selectedSymbols);
            }
            StockComparison.displayComparison(priceRecords, rankedSymbols);
            StockRanker.displayExplanations(priceRecords, rankedSymbols, goal);
            
        }
    }

    public static double readDouble(Scanner input, String prompt) {
        while(true) {
            System.out.println(prompt);
            try {
                double value = Double.parseDouble(input.nextLine().trim());
                if (!Double.isFinite(value)) {
                    System.out.println("Please enter a finite number.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a real number.");
            }
        }
    }
    public static int readPositiveInt(Scanner input, String prompt) {
        while (true) {
            System.out.println(prompt);
            try {
                int value = Integer.parseInt(input.nextLine().trim());
                if (value <= 0) {
                    System.out.println("Please enter a whole number greater than 0.");
                    continue;
                }
                return value;
            } catch (NumberFormatException e) {
                System.out.println("Please enter a whole number.");
            }
        }
    }
    public static double readRiskTolerance(Scanner input) {
        while(true) {
            System.out.println("Choose a volatility preference:");
            System.out.println("1. Low — monthly volatility below 5%");
            System.out.println("2. Medium — monthly volatility below 8%");
            System.out.println("3. High — monthly volatility below 12%");
            String riskToleranceChoice = input.nextLine().trim();
            if(riskToleranceChoice.equals("1")) {
                return 5.0;
            } else if(riskToleranceChoice.equals("2")) {
                return 8.0;
            } else if(riskToleranceChoice.equals("3")) {
                return 12.0;
            } else {
                System.out.println("Invalid Choice");
            }
        }
    }
}