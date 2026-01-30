package com.rafaeldeluca.tax.services;

import org.springframework.stereotype.Service;

@Service
public class BrazilianTaxService extends TaxService {

    @Override
    public double incomeTax(double amount) {
        return amount * 0.2;
    }

}
