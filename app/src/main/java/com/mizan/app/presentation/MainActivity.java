package com.mizan.app.presentation;

import android.os.Bundle;
import android.text.InputType;
import android.view.View;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.Spinner;
import android.widget.Toast;
import androidx.appcompat.app.AlertDialog;
import androidx.appcompat.app.AppCompatActivity;
import androidx.lifecycle.ViewModelProvider;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.mizan.app.data.local.Product;
import com.mizan.app.data.local.Sale;
import com.mizan.app.databinding.ActivityMainBinding;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private ActivityMainBinding binding;
    private ProductViewModel productViewModel;
    private SalesViewModel salesViewModel;
    private ProductAdapter adapter;
    private List<Product> currentProducts = new ArrayList<>();

    @Override protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        binding = ActivityMainBinding.inflate(getLayoutInflater());
        setContentView(binding.getRoot());

        productViewModel = new ViewModelProvider(this).get(ProductViewModel.class);
        salesViewModel = new ViewModelProvider(this).get(SalesViewModel.class);
        adapter = new ProductAdapter(product -> productViewModel.deleteProduct(product));
        binding.productsList.setLayoutManager(new LinearLayoutManager(this));
        binding.productsList.setAdapter(adapter);

        productViewModel.getProducts().observe(this, this::renderProducts);
        salesViewModel.getRevenue().observe(this, value ->
            binding.revenueValue.setText(String.format(Locale.FRANCE, "%.2f DH", value == null ? 0d : value)));
        salesViewModel.getSaleCount().observe(this, count ->
            binding.saleCount.setText((count == null ? 0 : count) + " vente(s) enregistrée(s)"));

        binding.addButton.setOnClickListener(v -> showAddProductDialog());
        binding.recordSaleButton.setOnClickListener(v -> showRecordSaleDialog());
    }

    private void renderProducts(List<Product> products) {
        currentProducts = products == null ? new ArrayList<>() : new ArrayList<>(products);
        adapter.submit(currentProducts);
        binding.emptyState.setVisibility(currentProducts.isEmpty() ? View.VISIBLE : View.GONE);
        binding.recordSaleButton.setEnabled(!currentProducts.isEmpty());

        double stockValue = 0;
        List<String> lowStockNames = new ArrayList<>();
        for (Product product : currentProducts) {
            stockValue += product.quantity * product.unitPrice;
            if (product.quantity <= 5) lowStockNames.add(product.name + " (" + product.quantity + ")");
        }
        binding.productCount.setText(String.valueOf(currentProducts.size()));
        binding.stockValue.setText(String.format(Locale.FRANCE, "%.2f DH", stockValue));
        if (lowStockNames.isEmpty()) {
            binding.lowStockAlert.setVisibility(View.GONE);
        } else {
            binding.lowStockAlert.setText("⚠ Stock faible (seuil : 5) : " + android.text.TextUtils.join(", ", lowStockNames));
            binding.lowStockAlert.setVisibility(View.VISIBLE);
        }
    }

    private void showAddProductDialog() {
        LinearLayout form = createForm();
        EditText name = field("Nom du produit", InputType.TYPE_CLASS_TEXT);
        EditText quantity = field("Quantité en stock", InputType.TYPE_CLASS_NUMBER);
        EditText price = field("Prix unitaire (DH)", InputType.TYPE_CLASS_NUMBER | InputType.TYPE_NUMBER_FLAG_DECIMAL);
        form.addView(name); form.addView(quantity); form.addView(price);
        new AlertDialog.Builder(this).setTitle("Nouveau produit").setView(form)
            .setNegativeButton("Annuler", null).setPositiveButton("Enregistrer", (dialog, which) -> {
                String productName = name.getText().toString().trim();
                try {
                    int q = Integer.parseInt(quantity.getText().toString().trim());
                    double p = parseAmount(price.getText().toString());
                    if (productName.isEmpty() || q < 0 || p < 0 || !Double.isFinite(p)) throw new IllegalArgumentException();
                    productViewModel.addProduct(productName, q, p);
                } catch (RuntimeException exception) {
                    Toast.makeText(this, "Vérifiez le nom, la quantité et le prix.", Toast.LENGTH_LONG).show();
                }
            }).show();
    }

    private void showRecordSaleDialog() {
        if (currentProducts.isEmpty()) {
            Toast.makeText(this, "Ajoutez d’abord un produit.", Toast.LENGTH_SHORT).show();
            return;
        }
        LinearLayout form = createForm();
        Spinner productSpinner = new Spinner(this);
        List<String> labels = new ArrayList<>();
        for (Product product : currentProducts) labels.add(product.name + " — stock : " + product.quantity);
        productSpinner.setAdapter(new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item, labels));
        EditText quantity = field("Quantité vendue", InputType.TYPE_CLASS_NUMBER);
        form.addView(productSpinner); form.addView(quantity);

        new AlertDialog.Builder(this).setTitle("Enregistrer une vente").setView(form)
            .setNegativeButton("Annuler", null).setPositiveButton("Valider", (dialog, which) -> {
                Product selected = currentProducts.get(productSpinner.getSelectedItemPosition());
                try {
                    int q = Integer.parseInt(quantity.getText().toString().trim());
                    if (q <= 0) throw new IllegalArgumentException();
                    Sale sale = new Sale(selected.id, selected.name, q, selected.unitPrice, System.currentTimeMillis());
                    salesViewModel.recordSale(sale, success -> runOnUiThread(() ->
                        Toast.makeText(this, success ? "Vente enregistrée et stock mis à jour." :
                            "Stock insuffisant. Vérifiez la quantité disponible.", Toast.LENGTH_LONG).show()));
                } catch (RuntimeException exception) {
                    Toast.makeText(this, "Saisissez une quantité valide.", Toast.LENGTH_LONG).show();
                }
            }).show();
    }

    private LinearLayout createForm() {
        LinearLayout form = new LinearLayout(this);
        form.setOrientation(LinearLayout.VERTICAL);
        form.setPadding(48, 8, 48, 0);
        return form;
    }

    private EditText field(String hint, int inputType) {
        EditText edit = new EditText(this);
        edit.setHint(hint);
        edit.setInputType(inputType);
        edit.setSingleLine(true);
        return edit;
    }

    private double parseAmount(String value) {
        return Double.parseDouble(value.trim().replace(',', '.'));
    }
}
