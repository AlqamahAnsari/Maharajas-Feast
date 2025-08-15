package com.example.maharajasfeast.ui.home;

public class MenuItem {
    private String name;
    private String description;
    private String price;   // keep string to show ₹ easily
    private int imageResId;

    public MenuItem(String name, String description, String price, int imageResId) {
        this.name = name;
        this.description = description;
        this.price = price;
        this.imageResId = imageResId;
    }

    public String getName() { return name; }
    public String getDescription() { return description; }
    public String getPrice() { return price; }
    public int getImageResId() { return imageResId; }
}
