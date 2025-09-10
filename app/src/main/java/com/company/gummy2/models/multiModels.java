package com.company.gummy2.models;

import java.io.Serializable;

public class multiModels implements Serializable {

    String pro_name;
    String pro_desc;
    int pro_price;
    String type;
    String img_url;

    public multiModels() {
    }

    public multiModels(String pro_name, String pro_desc, int pro_price, String type, String img_url) {
        this.pro_name = pro_name;
        this.pro_desc = pro_desc;
        this.pro_price = pro_price;
        this.type = type;
        this.img_url = img_url;
    }

    public String getPro_name() {
        return pro_name;
    }

    public void setPro_name(String pro_name) {
        this.pro_name = pro_name;
    }

    public String getPro_desc() {
        return pro_desc;
    }

    public void setPro_desc(String pro_desc) {
        this.pro_desc = pro_desc;
    }

    public int getPro_price() {
        return pro_price;
    }

    public void setPro_price(int pro_price) {
        this.pro_price = pro_price;
    }

    public String getType() {
        return type;
    }

    public void setType(String type) {
        this.type = type;
    }

    public String getImg_url() {
        return img_url;
    }

    public void setImg_url(String img_url) {
        this.img_url = img_url;
    }
}