package Probl3;
import Problemes.Probl3.ReceiptImpl;
import org.junit.jupiter.api.Assertions.*;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;
import java.util.function.BiFunction;

import static org.junit.Assert.assertEquals;

public class ValidParameters {
    private ReceiptImpl receipt;

    @BeforeEach
    public void setUp(){
        receipt = new ReceiptImpl();
    }

    @Test
    public void SequenceWith0Elements(){
        BigDecimal expected = BigDecimal.valueOf(0);
        assertEquals(0, expected.compareTo(receipt.getTotal()));
        receipt.addTaxes(BigDecimal.ZERO);
        assertEquals(0, expected.compareTo(receipt.getTotal()));
    }

    @Test
    public void SequenceWithMoreElements(){
        BigDecimal expectedBeforeTaxes = BigDecimal.valueOf(100.00);
        BigDecimal expectedAfterTaxes = BigDecimal.valueOf(121.00);
        receipt.addLine(BigDecimal.valueOf(12.25), 4);
        receipt.addLine(BigDecimal.valueOf(0.50), 2);
        receipt.addLine(BigDecimal.TEN, 5);
        BigDecimal total = receipt.getTotal();
        assertEquals(0, expectedBeforeTaxes.compareTo(total));
        receipt.addTaxes(BigDecimal.valueOf(21));
        assertEquals(0, expectedAfterTaxes.compareTo(receipt.getTotal()));
    }

    @Test
    public void SequenceWithMoreElementsAnd0OfTaxes(){
        BigDecimal expected = BigDecimal.valueOf(100.00);
        receipt.addLine(BigDecimal.valueOf(12.25), 4);
        receipt.addLine(BigDecimal.valueOf(0.50), 2);
        receipt.addLine(BigDecimal.TEN, 5);
        receipt.addTaxes(BigDecimal.ZERO);
        assertEquals(0, expected.compareTo(receipt.getTotal()));
    }
}
