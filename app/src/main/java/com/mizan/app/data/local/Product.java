package com.mizan.app.data.local;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "products")
public class Product {
    @PrimaryKey(autoGenerate = true) public long id;
    public String name;
    public int quantity;
    public double unitPrice;

    public Product(String name, int quantity, double unitPrice) {
        this.name = name; this.quantity = quantity; this.unitPrice = unitPrice;
    }
}
