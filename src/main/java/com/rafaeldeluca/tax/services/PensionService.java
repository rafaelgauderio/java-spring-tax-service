package com.rafaeldeluca.tax.services;

import org.springframework.stereotype.Service;

@Service
public class PensionService {

    protected double publicPension=0.06;
    protected double privatePension=0.03;

    public double getPublicPension() {
        return publicPension;
    }

    public void setPublicPension(double publicPension) {
        this.publicPension = publicPension;
    }

    public double getPrivatePension() {
        return privatePension;
    }

    public void setPrivatePension(double privatePension) {
        this.privatePension = privatePension;
    }

    public double discount(double amount) {
        return amount* (publicPension + privatePension);
    }
}
