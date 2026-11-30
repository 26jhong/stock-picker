# Stock Picker

A Java program that loads historical stock data and lets  investors
filter and compare stocks based on their goal: short term or long term.

## The Problem

I want to get into investing to make some passive income, however there are thousands of options/stocks to invest in and I don't know how to choose the stocks that would benefit my goals the most. 

## How It Works

1. Read monthly price records from `data/real_stocks.csv` into `StockPrice` objects.
2. Group records by symbol and sort each group from oldest to newest.
3. Ask the user for a goal, return threshold, and volatility preference.
4. Filter the records and let the user select at least two different qualifying stocks.
5. Rank the selections and display their statistics side by side.
6. Return to the goal menu for another comparison or exit.

![Stock Picker system flowchart](docs/Flowchart.png)

### Calculations and ranking

- **Total return:** `(last price - first price) / first price * 100`.
- **Annualized return (CAGR):** `((last price / first price)^(1 / years) - 1) * 100`, with years calculated as elapsed days divided by 365.25.
- **Monthly volatility:** population standard deviation of consecutive monthly returns, expressed as a percentage.
- **Recent return:** price change from the latest record on or before the three-month cutoff to the final record. The actual interval can exceed three months when no record exists exactly on the cutoff.
- **Short-term ranking:** descending recent return.
- **Long-term ranking:** descending CAGR.
- **Tie-breakers:** lower volatility, followed by alphabetical symbol order.


## Tech Stack

- **Language:** Java
- **Libraries:** OpenCSV, JUnit
- **External tools:** Historical stock prices in CSV format(Kaggle/Yahoo)
- **Data preparation:** Google Sheets.
- **Storage:** local CSV files; no database or live market API

## Setup and Run

1. Install a Java Development Kit (JDK), version 21, and Git. A JDK is required because it includes `javac`. An IDE is optional.
2. Verify the installations:

   ```bash
   java -version
   javac -version
   git --version
   ```

3. Clone the repository and enter its root folder:

   ```bash
   git clone https://github.com/26jhong/stock-picker.git
   cd stock-picker
   ```

4. Compile the source files:

   ```bash
   javac -d build src/*.java
   ```

5. Run from the repository root so the relative CSV path resolves correctly:

   ```bash
   java -cp build Main
   ```

   Enter `0` at the goal menu to exit. If the CSV cannot be found, confirm that your current directory contains both `src` and `data`, and that `data/real_stocks.csv` exists.

### Example session

Enter these answers in order:

```text
1
5
3
MSFT,AMZN
0
```

These choose short term, a minimum recent return of 5%, the high volatility preset (below 12%), the two symbols to compare, and finally exit after the goal menu returns.

The comparison portion of the output is:

```text
Metric                              AMZN          MSFT
Total return (%)                  449.02        241.76
Annualized return (%)              41.33         28.36
Monthly volatility (%)              8.12          6.16
Three-month return (%)             31.27         14.22
```

The complete output also lists qualifying stocks and messages for stocks with insufficient history. AMZN appears first because its recent return is higher.

## Data

Source: [S&P 500 Stock Data by Cam Nugent on Kaggle](https://www.kaggle.com/datasets/camnugent/sandp500).

The source is historical daily data. The application uses monthly observations, retaining each stock's last available closing price per month. History extends from February 2013 through January 2018. Some individual stocks can have shorter histories.

The input format is:

```text
Symbol,Date,Close
```

Dates use `yyyy-MM-dd`. The current scanner expects three simple comma-separated fields.



## Roadmap

- [x] Set up the repository and folders
- [x] Add sample data and the StockPrice class.
- [x] Load CSV data into Java objects.
- [x] Calculate stock statistics and add six JUnit tests.
- [x] Implement goal-based filtering.
- [x] Display selected stocks side by side.
- [x] Implement ranking and tie-breakers.
- [x] Add an interactive menu and numeric/symbol input validation.
- [x] Prepare the expanded monthly historical dataset.
- [x] Add volatility preference presets.
- [ ] Fix the long-term history check to use years instead of months.
- [ ] Print plain-language ranking explanations in the application.
- [ ] Handle malformed CSV rows and validate prices and duplicate dates.
- [ ] Add tests for recent-return cutoffs, filters, and ranking tie-breakers.
- [ ] Update the system diagram to match the final program.
- [ ] Verify setup and tests from a fresh GitHub clone.
- [ ] Record and link the video walkthrough.
- [ ] Add price-history charts in a future version.
- [ ] Add a graphical interface in a future version.

## Author

Justin Hong, https://github.com/26jhong
