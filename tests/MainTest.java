import static org.junit.jupiter.api.Assertions.*;

import java.util.Scanner;
import org.junit.jupiter.api.Test;

public class MainTest {

    @Test
    public void readDoubleRetriesInvalidInput() {
        try (Scanner input = new Scanner("hello\nNaN\n5.5\n")) {
            assertEquals(5.5, Main.readDouble(input, "Enter number:"), 0.000001);
        }
    }

    @Test
    public void readPositiveIntRejectsZeroAndDecimals() {
        try (Scanner input = new Scanner("0\n2.5\n3\n")) {
            assertEquals(3, Main.readPositiveInt(input, "Enter years:"));
        }
    }

    @Test
    public void riskToleranceRetriesInvalidChoice() {
        try (Scanner input = new Scanner("hello\n4\n2\n")) {
            assertEquals(8.0, Main.readRiskTolerance(input), 0.000001);
        }
    }
}
