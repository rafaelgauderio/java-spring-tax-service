package com.rafaeldeluca.tax.services;

import org.springframework.stereotype.Service;

@Service
public class BrazilianPensionService extends PensionService{

    @Override
    public double discount(double amount) {
        super.setPublicPension(0.06);
        super.setPrivatePension(0.04);
        return amount * (publicPension + privatePension);
    }
}
