package com.spendwise.app.database;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;
import com.spendwise.app.models.Expense;
import java.util.ArrayList;
import java.util.List;

public class DatabaseHelper extends SQLiteOpenHelper {
    private static final String DATABASE_NAME = "spendwise_v2.db";
    private static final int DATABASE_VERSION = 2;

    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL("CREATE TABLE transactions (" +
                "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "user_id TEXT, " +
                "type TEXT NOT NULL, " +
                "category TEXT NOT NULL, " +
                "amount REAL NOT NULL, " +
                "description TEXT, " +
                "date TEXT NOT NULL, " +
                "timestamp INTEGER)");
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        db.execSQL("DROP TABLE IF EXISTS transactions");
        onCreate(db);
    }

    public boolean insertTransaction(String userId, String type, String category, double amount, String description, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("user_id", userId);
        values.put("type", type);
        values.put("category", category);
        values.put("amount", amount);
        values.put("description", description);
        values.put("date", date);
        values.put("timestamp", System.currentTimeMillis());
        long result = db.insert("transactions", null, values);
        return result != -1;
    }

    public boolean updateTransaction(int id, String type, String category, double amount, String description, String date) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put("type", type);
        values.put("category", category);
        values.put("amount", amount);
        values.put("description", description);
        values.put("date", date);
        int rows = db.update("transactions", values, "id = ?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    public boolean deleteTransaction(int id) {
        SQLiteDatabase db = this.getWritableDatabase();
        int rows = db.delete("transactions", "id = ?", new String[]{String.valueOf(id)});
        return rows > 0;
    }

    public Expense getTransaction(int id) {
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM transactions WHERE id = ?", new String[]{String.valueOf(id)});
        if (cursor != null && cursor.moveToFirst()) {
            Expense expense = new Expense(
                    cursor.getInt(0),
                    cursor.getString(1),
                    cursor.getString(2),
                    cursor.getString(3),
                    cursor.getDouble(4),
                    cursor.getString(5),
                    cursor.getString(6),
                    cursor.getLong(7)
            );
            cursor.close();
            return expense;
        }
        if (cursor != null) cursor.close();
        return null;
    }

    public List<Expense> getAllTransactions(String userId) {
        List<Expense> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT * FROM transactions WHERE user_id = ? OR user_id IS NULL ORDER BY date DESC, id DESC", new String[]{userId});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(new Expense(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getDouble(4),
                        cursor.getString(5),
                        cursor.getString(6),
                        cursor.getLong(7)
                ));
            }
            cursor.close();
        }
        return list;
    }

    public List<Expense> getFilteredTransactions(String userId, String typeFilter, String categoryFilter, String searchQuery) {
        List<Expense> list = new ArrayList<>();
        SQLiteDatabase db = this.getReadableDatabase();
        StringBuilder query = new StringBuilder("SELECT * FROM transactions WHERE (user_id = ? OR user_id IS NULL)");
        List<String> args = new ArrayList<>();
        args.add(userId);

        if (typeFilter != null && !typeFilter.equals("All")) {
            query.append(" AND type = ?");
            args.add(typeFilter);
        }
        if (categoryFilter != null && !categoryFilter.equals("All")) {
            query.append(" AND category = ?");
            args.add(categoryFilter);
        }
        if (searchQuery != null && !searchQuery.trim().isEmpty()) {
            query.append(" AND (description LIKE ? OR category LIKE ? OR date LIKE ?)");
            String q = "%" + searchQuery.trim() + "%";
            args.add(q);
            args.add(q);
            args.add(q);
        }
        query.append(" ORDER BY date DESC, id DESC");

        Cursor cursor = db.rawQuery(query.toString(), args.toArray(new String[0]));
        if (cursor != null) {
            while (cursor.moveToNext()) {
                list.add(new Expense(
                        cursor.getInt(0),
                        cursor.getString(1),
                        cursor.getString(2),
                        cursor.getString(3),
                        cursor.getDouble(4),
                        cursor.getString(5),
                        cursor.getString(6),
                        cursor.getLong(7)
                ));
            }
            cursor.close();
        }
        return list;
    }

    public double[] getTotals(String userId) {
        double income = 0;
        double expense = 0;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT type, SUM(amount) FROM transactions WHERE user_id = ? OR user_id IS NULL GROUP BY type", new String[]{userId});
        if (cursor != null) {
            while (cursor.moveToNext()) {
                String type = cursor.getString(0);
                double sum = cursor.getDouble(1);
                if ("Income".equalsIgnoreCase(type)) {
                    income = sum;
                } else if ("Expense".equalsIgnoreCase(type)) {
                    expense = sum;
                }
            }
            cursor.close();
        }
        return new double[]{income, expense};
    }

    public double getMonthlyExpense(String userId, String yearMonthPrefix) {
        double totalExpense = 0;
        SQLiteDatabase db = this.getReadableDatabase();
        Cursor cursor = db.rawQuery("SELECT SUM(amount) FROM transactions WHERE (user_id = ? OR user_id IS NULL) AND type = 'Expense' AND date LIKE ?", new String[]{userId, yearMonthPrefix + "%"});
        if (cursor != null && cursor.moveToFirst()) {
            totalExpense = cursor.getDouble(0);
            cursor.close();
        }
        return totalExpense;
    }
}
