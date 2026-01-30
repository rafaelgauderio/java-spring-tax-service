package com.rafaeldeluca.tax.services;

import org.springframework.stereotype.Component;

@Component
public class BrazilianSalaryService extends SalaryService{

    public BrazilianSalaryService(BrazilianTaxService brazilianTaxService, BrazilianPensionService brazilianPensionService) {
        super(brazilianTaxService, brazilianPensionService);
    }
}
