package com.mizan.app.presentation;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.mizan.app.data.local.Product;
import com.mizan.app.data.repository.ProductRepository;
import java.util.List;

public class ProductViewModel extends AndroidViewModel {
    private final ProductRepository repository;
    private final LiveData<List<Product>> products;
    public ProductViewModel(@NonNull Application application) {
        super(application); repository = new ProductRepository(application); products = repository.observeProducts();
    }
    public LiveData<List<Product>> getProducts() { return products; }
    public void addProduct(String name, int quantity, double price) { repository.add(new Product(name, quantity, price)); }
    public void deleteProduct(Product product) { repository.delete(product); }
}
