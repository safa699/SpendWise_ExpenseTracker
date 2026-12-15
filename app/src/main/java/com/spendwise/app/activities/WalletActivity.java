package com.spendwise.app.activities;

import android.os.Bundle;
import android.text.Editable;
import android.text.TextWatcher;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ArrayAdapter;
import android.widget.EditText;
import android.widget.Spinner;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.spendwise.app.R;
import com.spendwise.app.adapters.ExpenseAdapter;
import com.spendwise.app.database.DatabaseHelper;
import com.spendwise.app.models.Expense;
import com.spendwise.app.utils.BottomNavHelper;
import java.util.List;

public class WalletActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private RecyclerView walletRecycler;
    private EditText walletSearch;
    private Spinner walletTypeSpinner, walletCategorySpinner;
    private String userId = "default_user";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_wallet);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) userId = user.getUid();

        dbHelper = new DatabaseHelper(this);
        walletRecycler = findViewById(R.id.walletRecycler);
        walletRecycler.setLayoutManager(new LinearLayoutManager(this));
        walletSearch = findViewById(R.id.walletSearch);
        walletTypeSpinner = findViewById(R.id.walletTypeSpinner);
        walletCategorySpinner = findViewById(R.id.walletCategorySpinner);

        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"All", "Expense", "Income"});
        walletTypeSpinner.setAdapter(typeAdapter);

        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"All", "Food", "Transport", "Shopping", "Bills", "Health", "Education", "Entertainment", "Salary", "Freelance", "Investment", "Business", "Gift", "Other"});
        walletCategorySpinner.setAdapter(catAdapter);

        walletSearch.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { filterTransactions(); }
            @Override public void afterTextChanged(Editable s) {}
        });

        AdapterView.OnItemSelectedListener spinnerListener = new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) { filterTransactions(); }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        };

        walletTypeSpinner.setOnItemSelectedListener(spinnerListener);
        walletCategorySpinner.setOnItemSelectedListener(spinnerListener);

        BottomNavHelper.setupBottomNav(this, "wallet");
    }

    @Override
    protected void onResume() {
        super.onResume();
        filterTransactions();
    }

    private void filterTransactions() {
        String type = walletTypeSpinner.getSelectedItem() != null ? walletTypeSpinner.getSelectedItem().toString() : "All";
        String category = walletCategorySpinner.getSelectedItem() != null ? walletCategorySpinner.getSelectedItem().toString() : "All";
        String query = walletSearch.getText() != null ? walletSearch.getText().toString() : "";

        List<Expense> list = dbHelper.getFilteredTransactions(userId, type, category, query);
        walletRecycler.setAdapter(new ExpenseAdapter(list));
    }
}
