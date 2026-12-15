package com.spendwise.app.activities;

import android.app.DatePickerDialog;
import android.os.Bundle;
import android.widget.ArrayAdapter;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Spinner;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.spendwise.app.R;
import com.spendwise.app.database.DatabaseHelper;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class AddExpenseActivity extends AppCompatActivity {
    private EditText amountEditText, descriptionEditText;
    private Spinner categorySpinner;
    private TextView dateText;
    private String selectedDate;
    private String userId = "default_user";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_add_expense);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) userId = user.getUid();

        amountEditText = findViewById(R.id.amount);
        descriptionEditText = findViewById(R.id.description);
        categorySpinner = findViewById(R.id.categorySpinner);
        dateText = findViewById(R.id.dateText);
        Button saveButton = findViewById(R.id.saveTransaction);

        ArrayAdapter<String> adapter = new ArrayAdapter<>(this, android.R.layout.simple_spinner_dropdown_item,
                new String[]{"Food", "Transport", "Shopping", "Bills", "Health", "Education", "Entertainment", "Other"});
        categorySpinner.setAdapter(adapter);

        Calendar calendar = Calendar.getInstance();
        selectedDate = new SimpleDateFormat("yyyy-MM-dd", Locale.US).format(calendar.getTime());
        dateText.setText(selectedDate);

        dateText.setOnClickListener(v -> {
            new DatePickerDialog(this, (view, year, month, dayOfMonth) -> {
                selectedDate = String.format(Locale.US, "%04d-%02d-%02d", year, month + 1, dayOfMonth);
                dateText.setText(selectedDate);
            }, calendar.get(Calendar.YEAR), calendar.get(Calendar.MONTH), calendar.get(Calendar.DAY_OF_MONTH)).show();
        });

        saveButton.setOnClickListener(v -> saveExpense());
    }

    private void saveExpense() {
        String amtStr = amountEditText.getText().toString().trim();
        if (amtStr.isEmpty()) {
            amountEditText.setError("Enter amount");
            amountEditText.requestFocus();
            return;
        }

        double amount;
        try {
            amount = Double.parseDouble(amtStr);
            if (amount <= 0) throw new NumberFormatException();
        } catch (NumberFormatException e) {
            amountEditText.setError("Enter a valid amount greater than 0");
            amountEditText.requestFocus();
            return;
        }

        String category = categorySpinner.getSelectedItem().toString();
        String description = descriptionEditText.getText().toString().trim();

        boolean success = new DatabaseHelper(this).insertTransaction(userId, "Expense", category, amount, description, selectedDate);
        if (success) {
            Toast.makeText(this, "Expense saved successfully", Toast.LENGTH_SHORT).show();
            finish();
        } else {
            Toast.makeText(this, "Error saving expense", Toast.LENGTH_SHORT).show();
        }
    }
}
