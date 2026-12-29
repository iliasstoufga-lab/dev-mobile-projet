package com.mizan.app.data.local;

import androidx.lifecycle.LiveData;
import androidx.room.Dao;
import androidx.room.Delete;
import androidx.room.Insert;
import androidx.room.Query;

import java.util.List;

@Dao
public interface ProductDao {
    @Query("SELECT * FROM products ORDER BY name COLLATE NOCASE ASC")
    LiveData<List<Product>> observeAll();
    @Query("SELECT COUNT(*) FROM products")
    LiveData<Integer> observeCount();
    @Insert long insert(Product product);
    @Delete void delete(Product product);
}
