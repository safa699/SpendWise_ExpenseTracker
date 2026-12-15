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
import java.util.List;

public class HistoryActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private RecyclerView expenseRecycler;
    private EditText searchQuery;
    private Spinner filterTypeSpinner, filterCategorySpinner;
    private String userId = "default_user";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_history);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) userId = user.getUid();

        dbHelper = new DatabaseHelper(this);
        expenseRecycler = findViewById(R.id.expenseRecycler);
        expenseRecycler.setLayoutManager(new LinearLayoutManager(this));
        searchQuery = findViewById(R.id.searchQuery);
        filterTypeSpinner = findViewById(R.id.filterTypeSpinner);
        filterCategorySpinner = findViewById(R.id.filterCategorySpinner);

        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"All", "Expense", "Income"});
        filterTypeSpinner.setAdapter(typeAdapter);

        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"All", "Food", "Transport", "Shopping", "Bills", "Health", "Education", "Entertainment", "Salary", "Freelance", "Investment", "Business", "Gift", "Other"});
        filterCategorySpinner.setAdapter(catAdapter);

        searchQuery.addTextChangedListener(new TextWatcher() {
            @Override public void beforeTextChanged(CharSequence s, int start, int count, int after) {}
            @Override public void onTextChanged(CharSequence s, int start, int before, int count) { filterTransactions(); }
            @Override public void afterTextChanged(Editable s) {}
        });

        AdapterView.OnItemSelectedListener spinnerListener = new AdapterView.OnItemSelectedListener() {
            @Override public void onItemSelected(AdapterView<?> parent, View view, int position, long id) { filterTransactions(); }
            @Override public void onNothingSelected(AdapterView<?> parent) {}
        };

        filterTypeSpinner.setOnItemSelectedListener(spinnerListener);
        filterCategorySpinner.setOnItemSelectedListener(spinnerListener);
    }

    @Override
    protected void onResume() {
        super.onResume();
        filterTransactions();
    }

    private void filterTransactions() {
        String type = filterTypeSpinner.getSelectedItem() != null ? filterTypeSpinner.getSelectedItem().toString() : "All";
        String category = filterCategorySpinner.getSelectedItem() != null ? filterCategorySpinner.getSelectedItem().toString() : "All";
        String query = searchQuery.getText() != null ? searchQuery.getText().toString() : "";

        List<Expense> list = dbHelper.getFilteredTransactions(userId, type, category, query);
        expenseRecycler.setAdapter(new ExpenseAdapter(list));
    }
}
