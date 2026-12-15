package com.spendwise.app.activities;

import android.os.Bundle;
import android.widget.Button;
import android.widget.EditText;
import android.widget.ProgressBar;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.spendwise.app.R;
import com.spendwise.app.database.DatabaseHelper;
import com.spendwise.app.notifications.NotificationHelper;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.Locale;

public class BudgetActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private EditText budgetAmountEditText;
    private TextView currentBudgetTextView, spentSummaryTextView;
    private ProgressBar budgetProgressBar;
    private String userId = "default_user";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_budget);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) userId = user.getUid();

        dbHelper = new DatabaseHelper(this);
        budgetAmountEditText = findViewById(R.id.budgetAmount);
        currentBudgetTextView = findViewById(R.id.currentBudget);
        spentSummaryTextView = findViewById(R.id.spentSummary);
        budgetProgressBar = findViewById(R.id.budgetProgressBar);
        Button saveBudgetButton = findViewById(R.id.saveBudget);

        loadBudgetInfo();

        saveBudgetButton.setOnClickListener(v -> saveBudget());
    }

    private void loadBudgetInfo() {
        float savedBudget = getSharedPreferences("spendwise", MODE_PRIVATE).getFloat("monthly_budget", 0f);
        String currentYearMonth = new SimpleDateFormat("yyyy-MM", Locale.US).format(Calendar.getInstance().getTime());
        double totalSpent = dbHelper.getMonthlyExpense(userId, currentYearMonth);

        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("en", "PK"));

        currentBudgetTextView.setText("Current Monthly Budget: " + (savedBudget > 0 ? format.format(savedBudget) : "Not Set"));
        spentSummaryTextView.setText("Total Spent This Month: " + format.format(totalSpent));
        budgetAmountEditText.setText(savedBudget > 0 ? String.valueOf(savedBudget) : "");

        if (savedBudget > 0) {
            int progress = (int) ((totalSpent / savedBudget) * 100);
            budgetProgressBar.setProgress(Math.min(progress, 100));
        } else {
            budgetProgressBar.setProgress(0);
        }
    }

    private void saveBudget() {
        String budgetStr = budgetAmountEditText.getText().toString().trim();
        if (budgetStr.isEmpty()) {
            budgetAmountEditText.setError("Enter monthly budget");
            return;
        }

        try {
            float budget = Float.parseFloat(budgetStr);
            if (budget <= 0) throw new NumberFormatException();

            getSharedPreferences("spendwise", MODE_PRIVATE).edit().putFloat("monthly_budget", budget).apply();
            Toast.makeText(this, "Monthly budget saved", Toast.LENGTH_SHORT).show();
            NotificationHelper.show(this, "Budget Updated", "Your monthly budget has been successfully set to Rs. " + budget);
            loadBudgetInfo();
        } catch (NumberFormatException e) {
            budgetAmountEditText.setError("Enter a valid positive number");
        }
    }
}
