package com.rafaeldeluca.tax.services;

import org.springframework.stereotype.Component;

//@Service do the same thing that @Component
@Component
public class TaxService  {

    public double incomeTax(double amount) {
        return amount * 0.18;
    }
}
