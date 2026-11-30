package com.codera.payroll;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.Test;

class PayslipTest {

    @Test
    void totalAddsTheBonus() {
        assertEquals(55000, new Payslip("anu", 50000, 5000).total());
    }

    @Test
    void noBonusMeansBasicOnly() {
        assertEquals(40000, new Payslip("kiran", 40000, 0).total());
    }

    @Test
    void keepsTheName() {
        assertEquals("priya", new Payslip("priya", 1, 0).name());
    }
}
