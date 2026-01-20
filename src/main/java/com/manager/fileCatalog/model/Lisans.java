package com.manager.fileCatalog.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.time.LocalDate;

@Entity
public class Lisans {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String lisansAdi;
    private LocalDate baslamaTarihi; // Yeni alan
    private LocalDate bitisTarihi; // Bitiş tarihi
    private String ilgiliKisi; // İlgili kişi
    private int lisansAdedi;
    private int siparisNo;// Lisans adedi
    private double birimFiyat; // Birim fiyat
    private double toplamFiyat; // Toplam fiyat
    private String filePath; //

    private String ilgiliKisi;
    private String ilgiliEmail;
    private boolean notificationSent = false;

    public int getSiparisNo() {
        return siparisNo;
    }

    public void setSiparisNo(int siparisNo) {
        this.siparisNo = siparisNo;
    }

    public LocalDate getBaslamaTarihi() {
        return baslamaTarihi;
    }

    public void setBaslamaTarihi(LocalDate baslamaTarihi) {
        this.baslamaTarihi = baslamaTarihi;
    }

    public int getLisansAdedi() {
        return lisansAdedi;
    }

    public void setLisansAdedi(int lisansAdedi) {
        this.lisansAdedi = lisansAdedi;
    }

    public double getBirimFiyat() {
        return birimFiyat;
    }

    public void setBirimFiyat(double birimFiyat) {
        this.birimFiyat = birimFiyat;
    }

    public double getToplamFiyat() {
        return toplamFiyat;
    }

    public void setToplamFiyat(double toplamFiyat) {
        this.toplamFiyat = toplamFiyat;
    }

    public String getFilePath() {
        return filePath;
    }

    public void setFilePath(String filePath) {
        this.filePath = filePath;
    }



    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getLisansAdi() {
        return lisansAdi;
    }

    public void setLisansAdi(String lisansAdi) {
        this.lisansAdi = lisansAdi;
    }

    public LocalDate getBitisTarihi() {
        return bitisTarihi;
    }

    public void setBitisTarihi(LocalDate bitisTarihi) {
        this.bitisTarihi = bitisTarihi;
    }

    public String getIlgiliKisi() {
        return ilgiliKisi;
    }

    public void setIlgiliKisi(String ilgiliKisi) {
        this.ilgiliKisi = ilgiliKisi;
    }
}
