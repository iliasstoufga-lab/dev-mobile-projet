package com.mizan.app.data.repository;

import android.content.Context;
import androidx.lifecycle.LiveData;
import com.mizan.app.data.local.MizanDatabase;
import com.mizan.app.data.local.Sale;
import com.mizan.app.data.local.SaleDao;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class SalesRepository {
    public interface Callback { void onResult(boolean success); }
    private final SaleDao dao;
    private final ExecutorService io = Executors.newSingleThreadExecutor();

    public SalesRepository(Context context) {
        dao = MizanDatabase.getInstance(context).saleDao();
    }

    public LiveData<Double> observeRevenue() { return dao.observeRevenue(); }
    public LiveData<Integer> observeSaleCount() { return dao.observeSaleCount(); }

    public void recordSale(Sale sale, Callback callback) {
        io.execute(() -> {
            boolean success = dao.recordSale(sale) > 0;
            if (callback != null) callback.onResult(success);
        });
    }
}
