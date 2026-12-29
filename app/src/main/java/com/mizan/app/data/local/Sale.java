package com.mizan.app.data.local;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "sales")
public class Sale {
    @PrimaryKey(autoGenerate = true) public long id;
    public long productId;
    public String productName;
    public int quantity;
    public double unitPrice;
    public double total;
    public long soldAt;

    public Sale(long productId, String productName, int quantity, double unitPrice, long soldAt) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.total = quantity * unitPrice;
        this.soldAt = soldAt;
    }
}
