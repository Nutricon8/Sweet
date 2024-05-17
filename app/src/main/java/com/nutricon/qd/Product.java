package com.nutricon.qd;

public class Product {
    public String id;
    public String title;
    public String price;
    public String image;
    public Boolean inStock;

    public Product(String id, String title, String price, String image, Boolean inStock) {
        this.id = id;
        this.title = title;
        this.price = price;
        this.image = image;
        this.inStock = inStock;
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

    public String getImage() {
        return image;
    }

    public Boolean getInStock() {
        return inStock;
    }
}
