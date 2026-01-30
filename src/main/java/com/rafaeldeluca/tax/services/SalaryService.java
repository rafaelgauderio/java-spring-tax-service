package com.rafaeldeluca.tax.services;

import com.rafaeldeluca.tax.entities.Employee;
import org.springframework.stereotype.Service;

@Service
public class SalaryService {

    private TaxService taxService;
    private PensionService pensionService;

    public SalaryService(TaxService taxService, PensionService pensionService) {
        this.taxService = taxService;
        this.pensionService = pensionService;
    }

    public double netSalary(Employee emp) {
        double grossSalary = emp.getGrossSalary();
        double netSalary = grossSalary - taxService.incomeTax(grossSalary) - pensionService.discount(grossSalary);
        return  netSalary;
    }
}
