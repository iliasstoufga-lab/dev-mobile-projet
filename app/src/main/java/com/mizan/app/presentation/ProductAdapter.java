package com.mizan.app.presentation;

import android.view.LayoutInflater;
import android.view.ViewGroup;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.mizan.app.data.local.Product;
import com.mizan.app.databinding.ItemProductBinding;
import java.text.NumberFormat;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class ProductAdapter extends RecyclerView.Adapter<ProductAdapter.ProductHolder> {
    public interface Listener { void onDelete(Product product); }
    private final List<Product> items = new ArrayList<>();
    private final Listener listener;
    public ProductAdapter(Listener listener) { this.listener = listener; }
    public void submit(List<Product> products) { items.clear(); if (products != null) items.addAll(products); notifyDataSetChanged(); }
    @NonNull @Override public ProductHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ProductHolder(ItemProductBinding.inflate(LayoutInflater.from(parent.getContext()), parent, false));
    }
    @Override public void onBindViewHolder(@NonNull ProductHolder holder, int position) { holder.bind(items.get(position)); }
    @Override public int getItemCount() { return items.size(); }
    class ProductHolder extends RecyclerView.ViewHolder {
        private final ItemProductBinding binding;
        ProductHolder(ItemProductBinding binding) { super(binding.getRoot()); this.binding = binding; }
        void bind(Product product) {
            binding.productName.setText(product.name);
            NumberFormat money = NumberFormat.getCurrencyInstance(Locale.FRANCE);
            binding.productDetails.setText("Stock : " + product.quantity + " · " + String.format(Locale.FRANCE, "%.2f DH", product.unitPrice) + " / unité");
            binding.deleteButton.setOnClickListener(v -> listener.onDelete(product));
        }
    }
}
