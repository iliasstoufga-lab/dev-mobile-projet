package com.mizan.app.presentation;

import android.app.Application;
import androidx.annotation.NonNull;
import androidx.lifecycle.AndroidViewModel;
import androidx.lifecycle.LiveData;
import com.mizan.app.data.local.Sale;
import com.mizan.app.data.repository.SalesRepository;

public class SalesViewModel extends AndroidViewModel {
    private final SalesRepository repository;
    public SalesViewModel(@NonNull Application application) {
        super(application);
        repository = new SalesRepository(application);
    }
    public LiveData<Double> getRevenue() { return repository.observeRevenue(); }
    public LiveData<Integer> getSaleCount() { return repository.observeSaleCount(); }
    public void recordSale(Sale sale, SalesRepository.Callback callback) {
        repository.recordSale(sale, callback);
    }
}
