package com.company.gummy2.models;

public class cardModels {
    String card_name;
    String card_no;
    String month;
    String year;
    String cvv;

    public cardModels() {
    }

    public cardModels(String card_name, String card_no, String month, String year, String cvv) {
        this.card_name = card_name;
        this.card_no = card_no;
        this.month = month;
        this.year = year;
        this.cvv = cvv;
    }

    public String getCard_name() {
        return card_name;
    }

    public void setCard_name(String card_name) {
        this.card_name = card_name;
    }

    public String getCard_no() {
        return card_no;
    }

    public void setCard_no(String card_no) {
        this.card_no = card_no;
    }

    public String getMonth() {
        return month;
    }

    public void setMonth(String month) {
        this.month = month;
    }

    public String getYear() {
        return year;
    }

    public void setYear(String year) {
        this.year = year;
    }

    public String getCvv() {
        return cvv;
    }

    public void setCvv(String cvv) {
        this.cvv = cvv;
    }
}
