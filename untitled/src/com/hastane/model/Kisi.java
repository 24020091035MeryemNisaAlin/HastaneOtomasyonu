package com.hastane.model;

public abstract class Kisi {
    protected String ad;
    protected String tcNo;

    public Kisi(String ad, String tcNo) {
        this.ad = ad;
        this.tcNo = tcNo;
    }

    public String getAd() { return ad; }
    public String getTcNo() { return tcNo; }
}