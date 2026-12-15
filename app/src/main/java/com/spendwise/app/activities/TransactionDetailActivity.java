package com.spendwise.app.activities;

import android.app.AlertDialog;
import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.spendwise.app.R;
import com.spendwise.app.database.DatabaseHelper;
import com.spendwise.app.models.Expense;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class TransactionDetailActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private int transactionId = -1;
    private Spinner typeSpinner, categorySpinner;
    private EditText amountEditText, descriptionEditText;
    private TextView dateText;
    private String selectedDate;
    private Expense currentExpense;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_transaction_detail);

        dbHelper = new DatabaseHelper(this);
        transactionId = getIntent().getIntExtra("transaction_id", -1);

        typeSpinner = findViewById(R.id.detailTypeSpinner);
        categorySpinner = findViewById(R.id.detailCategorySpinner);
        amountEditText = findViewById(R.id.detailAmount);
        descriptionEditText = findViewById(R.id.detailDescription);
        dateText = findViewById(R.id.detailDate);
        Button updateButton = findViewById(R.id.btnUpdate);
        Button deleteButton = findViewById(R.id.btnDelete);

        ArrayAdapter<String> typeAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Expense", "Income"});
        typeSpinner.setAdapter(typeAdapter);

        ArrayAdapter<String> catAdapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Food", "Transport", "Shopping", "Bills", "Health", "Education", "Entertainment", "Salary", "Freelance", "Investment", "Business", "Gift", "Other"});
        categorySpinner.setAdapter(catAdapter);

        if (transactionId != -1) {
            currentExpense = dbHelper.getTransaction(transactionId);
            if (currentExpense != null) {
                typeSpinner.setSelection(currentExpense.getType().equalsIgnoreCase("Income") ? 1 : 0);
                for (int i = 0; i < categorySpinner.getCount(); i++) {
                    if (categorySpinner.getItemAtPosition(i).toString().equalsIgnoreCase(currentExpense.getCategory())) {
                        categorySpinner.setSelection(i);
                        break;
                    }
                }
                amountEditText.setText(String.valueOf(currentExpense.getAmount()));
                descriptionEditText.setText(currentExpense.getDescription());
                selectedDate = currentExpense.getDate();
                dateText.setText(selectedDate);
            }
        }

        dateText.setOnClickListener(v -> {
            Calendar cal = Calendar.getInstance();
            new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                selectedDate = String.format(Locale.US, "%04d-%02d-%02d", year, month + 1, dayOfMonth);
                dateText.setText(selectedDate);
            }, cal.get(Calendar.YEAR), cal.get(Calendar.MONTH), cal.get(Calendar.DAY_OF_MONTH)).show();
        });

        updateButton.setOnClickListener(v -> updateTransaction());
        deleteButton.setOnClickListener(v -> confirmDelete());
    }

    private void updateTransaction() {
        if (transactionId == -1) return;
        String amtStr = amountEditText.getText().toString().trim();
        if (amtStr.isEmpty()) {
            amountEditText.setError("Enter amount");
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amtStr);
            if (amount <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            amountEditText.setError("Invalid amount");
            return;
        }

        String type = typeSpinner.getSelectedItem().toString();
        String category = categorySpinner.getSelectedItem().toString();
        String description = descriptionEditText.getText().toString().trim();

        boolean success = dbHelper.updateTransaction(transactionId, type, category, amount, description, selectedDate);
        if (success) {
            Toast.makeText(this, "Transaction updated successfully", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Failed to update transaction", Toast.LENGTH_SHORT).show();
        }
    }

    private void confirmDelete() {
        new AlertDialog.Builder(this)
                .setTitle("Delete Transaction")
                .setMessage("Are you sure you want to delete this transaction?")
                .setPositiveButton("Delete", (dialog, which) -> {
                    boolean success = dbHelper.deleteTransaction(transactionId);
                    if (success) {
                        Toast.makeText(this, "Transaction deleted", Toast.LENGTH_SHORT).show();
                        finish();
                    } else {
                        Toast.makeText(this, "Failed to delete transaction", Toast.LENGTH_SHORT).show();
                    }
                })
                .setNegativeButton("Cancel", null)
                .show();
    }
}
