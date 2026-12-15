package com.spendwise.app.activities;

import android.Manifest;
import android.content.Intent;
import android.content.pm.PackageManager;
import android.os.Build;
import android.os.Bundle;
import android.widget.ProgressBar;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.app.ActivityCompat;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.firebase.auth.FirebaseAuth;
import com.google.firebase.auth.FirebaseUser;
import com.spendwise.app.R;
import com.spendwise.app.adapters.ExpenseAdapter;
import com.spendwise.app.database.DatabaseHelper;
import com.spendwise.app.models.Expense;
import com.spendwise.app.notifications.NotificationHelper;
import com.spendwise.app.utils.BottomNavHelper;
import java.text.NumberFormat;
import java.text.SimpleDateFormat;
import java.util.Calendar;
import java.util.List;
import java.util.Locale;

public class MainActivity extends AppCompatActivity {
    private DatabaseHelper dbHelper;
    private TextView welcomeText, totalBalanceText, totalIncomeText, totalExpenseText, budgetStatusText;
    private ProgressBar budgetProgressBar;
    private RecyclerView recentRecycler;
    private String userId = "default_user";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        dbHelper = new DatabaseHelper(this);
        FirebaseUser user = FirebaseAuth.getInstance().getCurrentUser();
        if (user != null) {
            userId = user.getUid();
            welcomeText = findViewById(R.id.welcomeText);
            String email = user.getEmail();
            String name = email != null && email.contains("@") ? email.substring(0, email.indexOf("@")) : "User";
            welcomeText.setText("Hello, " + name + "!");
        }

        totalBalanceText = findViewById(R.id.totalBalance);
        totalIncomeText = findViewById(R.id.totalIncome);
        totalExpenseText = findViewById(R.id.totalExpense);
        budgetStatusText = findViewById(R.id.budgetStatusText);
        budgetProgressBar = findViewById(R.id.budgetProgressBar);
        recentRecycler = findViewById(R.id.recentRecycler);
        recentRecycler.setLayoutManager(new LinearLayoutManager(this));

        findViewById(R.id.quickAddExpense).setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AddExpenseActivity.class)));
        findViewById(R.id.quickAddIncome).setOnClickListener(v -> startActivity(new Intent(MainActivity.this, AddIncomeActivity.class)));
        findViewById(R.id.budgetCardContainer).setOnClickListener(v -> startActivity(new Intent(MainActivity.this, BudgetActivity.class)));
        findViewById(R.id.seeAllHistory).setOnClickListener(v -> startActivity(new Intent(MainActivity.this, WalletActivity.class)));
        findViewById(R.id.notificationBell).setOnClickListener(v -> startActivity(new Intent(MainActivity.this, BudgetActivity.class)));

        BottomNavHelper.setupBottomNav(this, "home");

        NotificationHelper.createChannel(this);
        requestNotificationPermission();
    }

    private void requestNotificationPermission() {
        if (Build.VERSION.SDK_INT >= 33 && ActivityCompat.checkSelfPermission(this, Manifest.permission.POST_NOTIFICATIONS) != PackageManager.PERMISSION_GRANTED) {
            ActivityCompat.requestPermissions(this, new String[]{Manifest.permission.POST_NOTIFICATIONS}, 101);
        }
    }

    @Override
    protected void onResume() {
        super.onResume();
        loadDashboardData();
    }

    private void loadDashboardData() {
        double[] totals = dbHelper.getTotals(userId);
        double income = totals[0];
        double expense = totals[1];
        double balance = income - expense;

        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("en", "PK"));
        totalIncomeText.setText(format.format(income));
        totalExpenseText.setText(format.format(expense));
        totalBalanceText.setText(format.format(balance));

        // Monthly budget check
        float monthlyBudget = getSharedPreferences("spendwise", MODE_PRIVATE).getFloat("monthly_budget", 0f);
        String currentYearMonth = new SimpleDateFormat("yyyy-MM", Locale.US).format(Calendar.getInstance().getTime());
        double monthlySpent = dbHelper.getMonthlyExpense(userId, currentYearMonth);

        if (monthlyBudget > 0) {
            int progress = (int) ((monthlySpent / monthlyBudget) * 100);
            budgetProgressBar.setProgress(Math.min(progress, 100));
            budgetStatusText.setText(String.format(Locale.US, "Monthly Budget: Rs. %.0f / %.0f (%d%%)", monthlySpent, monthlyBudget, progress));

            if (monthlySpent >= monthlyBudget) {
                NotificationHelper.show(this, "🚨 Budget Exceeded!", String.format(Locale.US, "You have exceeded your monthly budget of Rs. %.0f!", monthlyBudget));
            } else if (monthlySpent >= monthlyBudget * 0.8) {
                NotificationHelper.show(this, "⚠️ Budget Warning (80%)", String.format(Locale.US, "You have used 80%% of your monthly budget (Rs. %.0f / %.0f).", monthlySpent, monthlyBudget));
            }
        } else {
            budgetProgressBar.setProgress(0);
            budgetStatusText.setText("Monthly Budget: Not set (Tap to configure)");
        }

        List<Expense> allTransactions = dbHelper.getAllTransactions(userId);
        List<Expense> recentList = allTransactions.size() > 5 ? allTransactions.subList(0, 5) : allTransactions;
        recentRecycler.setAdapter(new ExpenseAdapter(recentList));
    }
}
