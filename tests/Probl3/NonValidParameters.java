package Probl3;
import Problemes.Probl3.ReceiptImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
public class NonValidParameters {
    private ReceiptImpl receipt;

    @BeforeEach
    public void setUp(){
        receipt = new ReceiptImpl();
    }

    @Test
    public void addingLinesWithIllegalParameters(){
        assertAll(() -> assertThrows(IllegalArgumentException.class, () -> receipt.addLine(null, 2)),
                () -> assertThrows(IllegalArgumentException.class, () -> receipt.addLine(BigDecimal.ZERO, 2)),
                () -> assertThrows(IllegalArgumentException.class, () -> receipt.addLine(BigDecimal.TEN, 0)),
                () -> assertThrows(IllegalArgumentException.class, () -> receipt.addLine(BigDecimal.TEN, -2)));
    }

    @Test
    public void addingTaxesWithIllegalParameters(){
        assertThrows(IllegalArgumentException.class, () -> receipt.addTaxes(BigDecimal.valueOf(-2)));
    }
}
