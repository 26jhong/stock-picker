# Stock Picker

A Java program that loads historical stock data and lets  investors
filter and compare stocks based on their goal: short term or long term.

## The Problem

People want to get into investing to make some passive income, however they don't know the first thing how to correctly invest to maximize their profit

## How It Works

1. Read monthly price records from `data/real_stocks.csv` into `StockPrice` objects.
2. Group records by symbol and sort each group from oldest to newest.
3. Ask the user for a goal, return threshold, and volatility preference.
4. Filter the records and let the user select at least two different qualifying stocks.
5. Rank the selections and display their statistics side by side.
6. Return to the goal menu for another comparison or exit.

![System diagram](docs/diagram.png)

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

## Setup

```bash
git clone https://github.com/26jhong/stock-picker
cd stock-picker
TBD
```

## Usage

```bash
TBD
```

## Roadmap

- [ ] Graphical Interface(GUI)
- [ ] Price History Charts
- [ ] Advanced metrics related to stocks
- [ ] Risk Tolerance

## Author

Justin Hong, https://github.com/26jhong
