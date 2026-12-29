package com.mizan.app.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Transaction;

@Dao
public abstract class SaleDao {
    @Insert protected abstract long insertSale(Sale sale);

    @Query("UPDATE products SET quantity = quantity - :quantity WHERE id = :productId AND quantity >= :quantity")
    protected abstract int decreaseStock(long productId, int quantity);

    @Query("SELECT COALESCE(SUM(total), 0) FROM sales")
    public abstract LiveData<Double> observeRevenue();

    @Query("SELECT COUNT(*) FROM sales")
    public abstract LiveData<Integer> observeSaleCount();

    @Transaction
    public long recordSale(Sale sale) {
        int updated = decreaseStock(sale.productId, sale.quantity);
        if (updated != 1) return -1L;
        return insertSale(sale);
    }
}
