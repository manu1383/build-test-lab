package edu.kettering.buildTestLab;

import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

class OrderPricingTest {

    private final OrderPricing pricing = new OrderPricing();


    @Test
    void emptyCartReturnsZero() {
        int total = pricing.totalCents(List.of());
        assertEquals(0, total);
    }


    @Test
    void subtotalAtOrAboveFreeShippingGetsFreeShipping() {
        // Subtotal = 5000 exactly
        List<OrderPricing.LineItem> items = List.of(
                new OrderPricing.LineItem("LAPTOP", 1, 5000)
        );

        int total = pricing.totalCents(items);

        assertEquals(5000, total);
    }

    
    // -------------------- Boundary / edge cases --------------------

    //ELIZABETHS TESTS
    @Test
    void subtotalJustBelowFreeShippingAddsShipping() {
        // Subtotal = 4999 just below free shipping threshold
        List<OrderPricing.LineItem> items = List.of(
                new OrderPricing.LineItem("LAPTOP", 1, 4999)
        );

        int total = pricing.totalCents(items);

        assertEquals(4999 + 799, total);
    }

    @Test
    void subtotalAboveFreeShippingDoesNotAddShipping() {
        // Subtotal = 5001 just above free shipping threshold
        List<OrderPricing.LineItem> items = List.of(
                new OrderPricing.LineItem("LAPTOP", 1, 5001)
        );

        int total = pricing.totalCents(items);

        assertEquals(5001, total);
    }

    @Test
    void bulkDiscountAppliedWhenTotalQuantityIsTen() {
        List<OrderPricing.LineItem> items = List.of(
                new OrderPricing.LineItem("PEN", 10, 200)
        );

        int total = pricing.totalCents(items);

        assertEquals(2499, total);
    }


    // -------------------- Validation tests --------------------

    @Test
    void nullItemListThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> pricing.totalCents(null));
    }

    //ELIZABETHS TESTS
    @Test
    void nullItemInsideListThrowsException() {
        List<OrderPricing.LineItem> items = List.of(
                new OrderPricing.LineItem("NOTEBOOK", 1, 300),
                null);

        assertThrows(IllegalArgumentException.class,
                () -> pricing.totalCents(items));
    }

    @Test
    void quantityZeroThrowsException() {
        assertThrows(IllegalArgumentException.class,
                () -> new OrderPricing.LineItem("PENCIL", 0,100)
        );
    }

    @Test
    void largeCartCalculatesCorrectly() {
        List<OrderPricing.LineItem> items = List.of(
                new OrderPricing.LineItem("ITEM1", 3, 1000), 
                new OrderPricing.LineItem("ITEM2", 4, 2000), 
                new OrderPricing.LineItem("ITEM3", 2, 500) 
        );

        int total = pricing.totalCents(items);

        
        assertEquals(12000, total);
    }

}

