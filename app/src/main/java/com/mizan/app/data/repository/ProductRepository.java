package com.mizan.app.data.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.mizan.app.data.local.MizanDatabase;
import com.mizan.app.data.local.Product;
import com.mizan.app.data.local.ProductDao;
import java.util.List;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class ProductRepository {
    private final ProductDao dao;
    private final ExecutorService io = Executors.newSingleThreadExecutor();
    public ProductRepository(Context context) { dao = MizanDatabase.getInstance(context).productDao(); }
    public LiveData<List<Product>> observeProducts() { return dao.observeAll(); }
    public void add(Product product) { io.execute(() -> dao.insert(product)); }
    public void delete(Product product) { io.execute(() -> dao.delete(product)); }
}
