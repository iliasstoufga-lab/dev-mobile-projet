package com.mizan.app.presentation;

import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mizan.app.data.local.Product;
import com.mizan.app.databinding.ActivityMainBinding;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private ProductViewModel viewModel;
    private ProductAdapter adapter;
    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater()); setContentView(binding.getRoot());
        viewModel = new ViewModelProvider(this).get(ProductViewModel.class);
        adapter = new ProductAdapter(product -> viewModel.deleteProduct(product));
        binding.productsList.setLayoutManager(new LinearLayoutManager(this)); binding.productsList.setAdapter(adapter);
        viewModel.getProducts().observe(this, this::renderProducts);
        binding.addButton.setOnClickListener(v -> showAddProductDialog());
    }
    private void renderProducts(List<Product> products) {
        adapter.submit(products);
        binding.emptyState.setVisibility(products == null || products.isEmpty() ? View.VISIBLE : View.GONE);
        int count = products == null ? 0 : products.size();
        double total = 0;
        if (products != null) for (Product p : products) total += p.quantity * p.unitPrice;
        binding.productCount.setText(String.valueOf(count));
        binding.stockValue.setText(String.format(Locale.FRANCE, "%.2f DH", total));
    }
    private void showAddProductDialog() {
        android.widget.LinearLayout form = new android.widget.LinearLayout(this);
        form.setOrientation(android.widget.LinearLayout.VERTICAL); form.setPadding(48, 8, 48, 0);
        EditText name = field("Nom du produit", InputType.TYPE_CLASS_TEXT);
        EditText quantity = field("Quantité en stock", InputType.TYPE_CLASS_NUMBER);
        EditText price = field("Prix unitaire (DH)", InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        form.addView(name); form.addView(quantity); form.addView(price);
        new AlertDialog.Builder(this).setTitle("Nouveau produit").setView(form)
            .setNegativeButton("Annuler", null).setPositiveButton("Enregistrer", (d, w) -> {
                String n = name.getText().toString().trim();
                try {
                    int q = Integer.parseInt(quantity.getText().toString().trim());
                    double p = Double.parseDouble(price.getText().toString().trim().replace(',', '.'));
                    if (n.isEmpty() || q < 0 || p < 0 || !Double.isFinite(p)) throw new IllegalArgumentException();
                    viewModel.addProduct(n, q, p);
                } catch (Exception e) { Toast.makeText(this, "Vérifiez le nom, la quantité et le prix.", Toast.LENGTH_LONG).show(); }
            }).show();
    }
    private EditText field(String hint, int inputType) {
        EditText edit = new EditText(this); edit.setHint(hint); edit.setInputType(inputType);
        edit.setSingleLine(true); return edit;
    }
}
