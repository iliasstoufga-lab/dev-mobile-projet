package com.mizan.app;

import com.mizan.app.data.local.Sale;
import org.junit.Test;
import static org.junit.Assert.*;

public class BasicValidationTest {
    @Test public void saleTotalIsQuantityTimesUnitPrice() {
        Sale sale = new Sale(4L, "Cahier", 3, 12.5, 1000L);
        assertEquals(37.5, sale.total, 0.0001);
    }

    @Test public void saleKeepsProductIdentityAndTimestamp() {
        Sale sale = new Sale(9L, "Stylo", 2, 4.0, 123456L);
        assertEquals(9L, sale.productId);
        assertEquals("Stylo", sale.productName);
        assertEquals(123456L, sale.soldAt);
    }

    @Test public void zeroQuantityProducesZeroTotal() {
        Sale sale = new Sale(1L, "Test", 0, 99.0, 1L);
        assertEquals(0.0, sale.total, 0.0001);
    }
}
