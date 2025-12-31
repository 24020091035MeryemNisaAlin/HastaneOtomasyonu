import com.hastane.model.Hasta;
import com.hastane.service.OtomasyonServis;

import javax.swing.*;
import java.awt.*;

public class Main {
    public static void main(String[] args) {
        // Senin servis sınıfını başlatıyoruz
        OtomasyonServis servis = new OtomasyonServis();

        // Ana Pencere Tasarımı
        JFrame frame = new JFrame("Java Akıllı Hastane Sistemi");
        frame.setSize(500, 450);
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setLayout(new BorderLayout(10, 10));

        // Başlık Paneli
        JPanel header = new JPanel();
        header.setBackground(new Color(33, 150, 243)); // Modern Mavi
        JLabel baslik = new JLabel("AKILLI HASTANE OTOMASYONU");
        baslik.setForeground(Color.WHITE);
        baslik.setFont(new Font("Arial", Font.BOLD, 18));
        header.add(baslik);
        frame.add(header, BorderLayout.NORTH);

        // Menü Butonları
        JPanel menu = new JPanel(new GridLayout(3, 1, 15, 15));
        menu.setBorder(BorderFactory.createEmptyBorder(20, 50, 20, 50));

        JButton btnEkle = new JButton("Yeni Hasta Kaydı Yap");
        JButton btnListe = new JButton("Bekleyen Hastaları Görüntüle");
        JButton btnCikis = new JButton("Sistemden Güvenli Çıkış");


        btnEkle.addActionListener(e -> {
            String ad = JOptionPane.showInputDialog(frame, "Hastanın Adı ve Soyadı:");
            String tc = JOptionPane.showInputDialog(frame, "TC Kimlik Numarası:");
            String sikayet = JOptionPane.showInputDialog(frame, "Şikayeti nedir?");

            if (ad != null && tc != null && sikayet != null) {

                Hasta yeniHasta = new Hasta(ad, tc, sikayet);


                servis.hastaKaydet(yeniHasta);


                String yonlendirme = servis.bolumAnalizi(sikayet);

                JOptionPane.showMessageDialog(frame,
                        "Hasta Kaydedildi!\n\n" +
                                "Yönlendirilen Bölüm: " + yonlendirme,
                        "Başarılı", JOptionPane.INFORMATION_MESSAGE);
            }
        });


        btnListe.addActionListener(e -> {
            if (servis.getHastaListesi().isEmpty()) {
                JOptionPane.showMessageDialog(frame, "Şu an bekleyen hasta yok.");
            } else {
                StringBuilder sb = new StringBuilder("--- BEKLEYEN HASTA LİSTESİ ---\n\n");
                for (Hasta h : servis.getHastaListesi()) {
                    sb.append(h.toString()).append("\n"); // Senin toString metodunu kullanır
                }
                JOptionPane.showMessageDialog(frame, sb.toString());
            }
        });

        btnCikis.addActionListener(e -> System.exit(0));

        menu.add(btnEkle);
        menu.add(btnListe);
        menu.add(btnCikis);
        frame.add(menu, BorderLayout.CENTER);


        frame.setLocationRelativeTo(null);
        frame.setVisible(true);
    }
}