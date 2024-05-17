package com.nutricon.qd;

import android.provider.Settings;

import java.util.Date;
import java.util.UUID;

public class Order {
    public String id;
    public String title;
    public String price;
    public String total;
    public String amount;
    public String username;
    public String phone;
    public String date;
    public String status;// completed/pending/canceled

    public Order(String id, String title, String price, String total, String amount, String username, String phone, String date, String status) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.total = total;
        this.amount = amount;
        this.username = username;
        this.phone = phone;
        this.date = date;
        this.status = status;
    }

    public String getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public String getPrice() {
        return price;
    }

    public String getTotal() {
        return total;
    }

    public String getAmount() {
        return amount;
    }

    public String getUsername() {
        return username;
    }

    public String getPhone() {
        return phone;
    }

    public String getDate() {
        return date;
    }

    public String getStatus() {
        return status;
    }

    /*public void setStatus(String status) {
        this.status = status;
    }*/

}
