import org.junit.jupiter.api.Test;
import java.math.BigDecimal;
import java.math.MathContext;
import java.math.RoundingMode;
import static org.junit.jupiter.api.Assertions.*;

public class TaylorLnTest {

    @Test
    void testLnOne() {
        BigDecimal result = TaylorLn.compLn(new BigDecimal("1"), 10);
        assertTrue(result.abs().compareTo(new BigDecimal("1E-9")) < 0,
                "ln(1) должно быть около 0");
    }

    @Test
    void testLnHalf() {
        BigDecimal expected = new BigDecimal(Math.log(0.5), new MathContext(15, RoundingMode.HALF_UP));
        BigDecimal result = TaylorLn.compLn(new BigDecimal("0.5"), 10);
        BigDecimal diff = result.subtract(expected).abs();
        assertTrue(diff.compareTo(new BigDecimal("1E-5")) < 0,
                "Ошибка ln(0.5) слишком велика: " + diff);
    }

    @Test
    void testLn1_5() {
        BigDecimal expected = new BigDecimal(Math.log(1.5), new MathContext(15, RoundingMode.HALF_UP));
        BigDecimal result = TaylorLn.compLn(new BigDecimal("1.5"), 10);
        BigDecimal diff = result.subtract(expected).abs();
        assertTrue(diff.compareTo(new BigDecimal("1E-5")) < 0,
                "Ошибка ln(1.5) слишком велика: " + diff);
    }

    @Test
    void testPrecisionIncreasesWithK() {
        BigDecimal x = new BigDecimal("1.3");
        BigDecimal ln = new BigDecimal(Math.log(1.3), new MathContext(20, RoundingMode.HALF_UP));

        BigDecimal lowPrecision = TaylorLn.compLn(x, 5);
        BigDecimal highPrecision = TaylorLn.compLn(x, 12);

        BigDecimal diffLow = lowPrecision.subtract(ln).abs();
        BigDecimal diffHigh = highPrecision.subtract(ln).abs();

        assertTrue(diffHigh.compareTo(diffLow) < 0,
                "При большем k точность должна улучшаться");
    }
}
