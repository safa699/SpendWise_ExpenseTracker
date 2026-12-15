package com.spendwise.app.utils;

import android.app.Activity;
import android.content.Intent;
import android.view.View;
import com.spendwise.app.R;
import com.spendwise.app.activities.AddExpenseActivity;
import com.spendwise.app.activities.MainActivity;
import com.spendwise.app.activities.ProfileActivity;
import com.spendwise.app.activities.StatisticsActivity;
import com.spendwise.app.activities.WalletActivity;

public class BottomNavHelper {
    public static void setupBottomNav(Activity activity, String currentScreen) {
        View navHome = activity.findViewById(R.id.navHome);
        View navStats = activity.findViewById(R.id.navStats);
        View navAdd = activity.findViewById(R.id.navAdd);
        View navWallet = activity.findViewById(R.id.navWallet);
        View navProfile = activity.findViewById(R.id.navProfile);

        if (navHome != null && !currentScreen.equals("home")) {
            navHome.setOnClickListener(v -> {
                activity.startActivity(new Intent(activity, MainActivity.class));
                activity.finish();
                activity.overridePendingTransition(0, 0);
            });
        }

        if (navStats != null && !currentScreen.equals("stats")) {
            navStats.setOnClickListener(v -> {
                activity.startActivity(new Intent(activity, StatisticsActivity.class));
                activity.finish();
                activity.overridePendingTransition(0, 0);
            });
        }

        if (navAdd != null) {
            navAdd.setOnClickListener(v -> {
                activity.startActivity(new Intent(activity, AddExpenseActivity.class));
            });
        }

        if (navWallet != null && !currentScreen.equals("wallet")) {
            navWallet.setOnClickListener(v -> {
                activity.startActivity(new Intent(activity, WalletActivity.class));
                activity.finish();
                activity.overridePendingTransition(0, 0);
            });
        }

        if (navProfile != null && !currentScreen.equals("profile")) {
            navProfile.setOnClickListener(v -> {
                activity.startActivity(new Intent(activity, ProfileActivity.class));
                activity.finish();
                activity.overridePendingTransition(0, 0);
            });
        }
    }
}
