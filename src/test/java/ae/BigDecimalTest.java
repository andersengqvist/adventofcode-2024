package ae;

import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.math.RoundingMode;

public class BigDecimalTest {

    @Test
    public void testIt() {
        BigDecimal biggen = new BigDecimal("100").setScale(100, RoundingMode.HALF_EVEN);
        BigDecimal result = biggen.divide(new BigDecimal("3"), RoundingMode.HALF_EVEN);
        System.out.println(result);
        BigDecimal huu = result.multiply(new BigDecimal("3"));
        System.out.println(huu);

    }
}
