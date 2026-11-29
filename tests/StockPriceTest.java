import static org.junit.jupiter.api.Assertions.*;

import java.time.LocalDate;
import org.junit.jupiter.api.Test;

public class StockPriceTest {

    @Test
    public void stockPriceStoresItsValues() {
        LocalDate date = LocalDate.of(2024, 1, 1);
        StockPrice stock = new StockPrice("AAA", date, 100.0);

        assertEquals("AAA", stock.getSymbol());
        assertEquals(date, stock.getDate());
        assertEquals(100.0, stock.getClose(), 0.000001);
    }

}
