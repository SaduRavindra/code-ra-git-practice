package com.codera.payroll;

import com.fasterxml.jackson.databind.ObjectMapper;

public class PayrollApp {

    public static void main(String[] args) throws Exception {
        Payslip slip = new Payslip("anu", 50000, 6000);
        System.out.println(new ObjectMapper().writeValueAsString(slip));
        System.out.println("total: " + slip.total());
    }
}
