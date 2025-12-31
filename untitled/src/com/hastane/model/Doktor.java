package com.hastane.model;

public class Doktor extends Kisi {
    private String uzmanlik;

    public Doktor(String ad, String tcNo, String uzmanlik) {
        super(ad, tcNo);
        this.uzmanlik = uzmanlik;
    }

    public String getUzmanlik() { return uzmanlik; }
}