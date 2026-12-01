package Probl3;
import Exceptions.IsClosedException;
import Problemes.Probl3.ReceiptImpl;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.math.BigDecimal;

import static org.junit.jupiter.api.Assertions.*;
public class ClosedReceipt {
    private ReceiptImpl receipt;

    @BeforeEach
    public void setUp(){
        receipt = new ReceiptImpl();
        receipt.addTaxes(BigDecimal.valueOf(21));
    }

    @Test
    public void addingLineOnAFinishedReceipt(){
        assertThrows(IsClosedException.class, () -> receipt.addLine(BigDecimal.TEN, 5));
    }

    @Test
    public void addingTaxesOnAFinishedReceipt(){
        assertThrows(IsClosedException.class, () -> receipt.addTaxes(BigDecimal.valueOf(21)));
    }
}
