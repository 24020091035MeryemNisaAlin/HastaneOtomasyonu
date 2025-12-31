package com.hastane.model;

public class Hasta extends Kisi {
    private String sikayet;

    public Hasta(String ad, String tcNo, String sikayet) {
        super(ad, tcNo);
        this.sikayet = sikayet;
    }

    public String getSikayet() { return sikayet; }

    @Override
    public String toString() {
        return "ID: " + tcNo + " | İsim: " + ad + " | Şikayet: " + sikayet;
    }
}