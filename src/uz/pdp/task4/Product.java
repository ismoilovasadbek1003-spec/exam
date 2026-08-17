package uz.pdp.task4;

import java.io.Serializable;

public class Product implements Serializable {
    private String name;
    private int price;
    private Category category;
    private Serializable serialVersionUID;

    public Product(String name, int price, Category category, Serializable serialVersionUID) {
        this.name = name;
        this.price = price;
        this.category = category;
        this.serialVersionUID = serialVersionUID;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public Category getCategory() {
        return category;
    }

    public void setCategory(Category category) {
        this.category = category;
    }

    public Serializable getSerialVersionUID() {
        return serialVersionUID;
    }

    public void setSerialVersionUID(Serializable serialVersionUID) {
        this.serialVersionUID = serialVersionUID;
    }
}
