package com.example.rsscurrencyconverter.data;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Currency {
    /*
    ccy	Код валюти (довідник кодів валют: https://ru.wikipedia.org/wiki/Коды_валют)
    base_ccy	Код національної валюти
    buy	Курс купівлі
    sale	Курс продажу*/
    public static final Currency BASE = new Currency(0,"BASE", 0.0, "BS", LocalDateTime.now().format(DateTimeFormatter.ISO_DATE_TIME));
    private int r030;
    private String txt;
    private double rate;
    private String cc;
    private String exchangedate;

    public Currency() {
    }

    public Currency(int r030, String txt, double rate, String cc, String exchangedate) {
        this.r030 = r030;
        this.txt = txt;
        this.rate = rate;
        this.cc = cc;
        this.exchangedate = exchangedate;
    }

    public int getR030() {
        return r030;
    }

    public void setR030(int r030) {
        this.r030 = r030;
    }

    public String getTxt() {
        return txt;
    }

    public void setTxt(String txt) {
        this.txt = txt;
    }

    public double getRate() {
        return rate;
    }

    public void setRate(double rate) {
        this.rate = rate;
    }

    public String getCc() {
        return cc;
    }

    public void setCc(String cc) {
        this.cc = cc;
    }

    public String getExchangedate() {
        return exchangedate;
    }

    public void setExchangedate(String exchangedate) {
        this.exchangedate = exchangedate;
    }

    @Override
    public String toString() {
        return "Currency{" +
                "r030=" + r030 +
                ", txt='" + txt + '\'' +
                ", rate=" + rate +
                ", cc='" + cc + '\'' +
                ", exchangedate='" + exchangedate + '\'' +
                '}';
    }
}
