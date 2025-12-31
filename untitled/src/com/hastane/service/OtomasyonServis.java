package com.hastane.service;

import com.hastane.model.Hasta;
import java.util.ArrayList;
import java.util.List;

public class OtomasyonServis {
    private List<Hasta> hastaListesi = new ArrayList<>();

    // Şaşırtıcı Akıllı Triyaj Özelliği
    public String bolumAnalizi(String sikayet) {
        String s = sikayet.toLowerCase();

        // Acil durum kontrolü (Şaşırtıcı dokunuş)
        if (s.contains("kalp") || s.contains("nefes") || s.contains("göğüs")) {
            return "Kardiyoloji (!!! ACİL DURUM UYARISI: Hastayı hemen 1. odaya alın!)";
        }

        if (s.contains("göz") || s.contains("bulanık")) return "Göz Hastalıkları";
        if (s.contains("baş") || s.contains("başım")) return "Nöroloji";
        if (s.contains("karın") || s.contains("mide")) return "Gastroloji";
        if (s.contains("diş") || s.contains("çürük")) return "Diş Polikliniği";

        return "Dahiliye (Genel)";
    }

    public void hastaKaydet(Hasta hasta) {
        hastaListesi.add(hasta);
    }

    public List<Hasta> getHastaListesi() {
        return hastaListesi;
    }
}