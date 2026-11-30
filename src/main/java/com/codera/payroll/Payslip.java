package com.codera.payroll;

public record Payslip(String name, int basic, int bonus) {

    public int total() {
        return basic + bonus;
    }
}
