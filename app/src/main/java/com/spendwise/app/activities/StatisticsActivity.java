package com.spendwise.app.activities;

import android.graphics.Typeface;
import android.os.Bundle;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.spendwise.app.R;
import com.spendwise.app.database.DatabaseHelper;
import com.spendwise.app.models.Expense;
import com.spendwise.app.utils.BottomNavHelper;
import java.text.NumberFormat;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

public class StatisticsActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private TextView totalIncomeText, totalExpenseText;
    private LinearLayout breakdownContainer;
    private String userId = "default_user";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_statistics);

        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) userId = user.getUid();

        dbHelper = new DatabaseHelper(this);
        totalIncomeText = findViewById(R.id.statsTotalIncome);
        totalExpenseText = findViewById(R.id.statsTotalExpense);
        breakdownContainer = findViewById(R.id.categoryBreakdownContainer);

        BottomNavHelper.setupBottomNav(this, "stats");
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadStatistics();
    }

    private void loadStatistics() {
        double[] totals = dbHelper.getTotals(userId);
        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("en", "PK"));
        totalIncomeText.setText(format.format(totals[0]));
        totalExpenseText.setText(format.format(totals[1]));

        List<Expense> transactions = dbHelper.getAllTransactions(userId);
        Map<String, Double> categoryMap = new HashMap<>();

        for (Expense e : transactions) {
            if ("Expense".equalsIgnoreCase(e.getType())) {
                String cat = e.getCategory();
                double amt = categoryMap.containsKey(cat) ? categoryMap.get(cat) + e.getAmount() : e.getAmount();
                categoryMap.put(cat, amt);
            }
        }

        breakdownContainer.removeAllViews();
        for (Map.Entry<String, Double> entry : categoryMap.entrySet()) {
            LinearLayout row = new LinearLayout(this);
            row.setOrientation(LinearLayout.HORIZONTAL);
            row.setPadding(16, 16, 16, 16);
            row.setBackgroundResource(R.drawable.bg_card);
            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(
                    LinearLayout.LayoutParams.MATCH_PARENT,
                    LinearLayout.LayoutParams.WRAP_CONTENT
            );
            params.setMargins(0, 0, 0, 12);
            row.setLayoutParams(params);

            TextView nameView = new TextView(this);
            nameView.setLayoutParams(new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1f));
            nameView.setText(entry.getKey());
            nameView.setTextColor(getResources().getColor(android.R.color.white));
            nameView.setTextSize(15f);

            TextView amtView = new TextView(this);
            amtView.setLayoutParams(new LinearLayout.LayoutParams(LinearLayout.LayoutParams.WRAP_CONTENT, LinearLayout.LayoutParams.WRAP_CONTENT));
            amtView.setText(format.format(entry.getValue()));
            amtView.setTextColor(getResources().getColor(R.color.expense_pink));
            amtView.setTextSize(15f);
            amtView.setTypeface(null, Typeface.BOLD);

            row.addView(nameView);
            row.addView(amtView);
            breakdownContainer.addView(row);
        }
    }
}
