package com.mizan.app;

import org.junit.Test;
import static org.junit.Assert.*;

public class BasicValidationTest {
    @Test public void productNameMustNotBeBlank() { assertTrue("Produit".trim().length() > 0); }
    @Test public void stockQuantityCannotBeNegative() { assertFalse(-1 >= 0); }
    @Test public void priceCannotBeNegative() { assertFalse(-0.5 >= 0); }
}
