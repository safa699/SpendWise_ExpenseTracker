package com.spendwise.app.adapters;

import android.content.Intent;
import android.graphics.Color;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.spendwise.app.R;
import com.spendwise.app.activities.TransactionDetailActivity;
import com.spendwise.app.models.Expense;
import java.text.NumberFormat;
import java.util.List;
import java.util.Locale;

public class ExpenseAdapter extends RecyclerView.Adapter<ExpenseAdapter.Holder> {
    private final List<Expense> data;

    public ExpenseAdapter(List<Expense> data) {
        this.data = data;
    }

    @NonNull
    @Override
    public Holder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.row_expense, parent, false);
        return new Holder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull Holder holder, int position) {
        Expense expense = data.get(position);
        boolean isIncome = "Income".equalsIgnoreCase(expense.getType());

        holder.title.setText(expense.getCategory() + " • " + expense.getType());
        String detailText = expense.getDate();
        if (expense.getDescription() != null && !expense.getDescription().trim().isEmpty()) {
            detailText += " | " + expense.getDescription();
        }
        holder.detail.setText(detailText);

        NumberFormat format = NumberFormat.getCurrencyInstance(new Locale("en", "PK"));
        String amtStr = format.format(expense.getAmount());
        holder.amount.setText((isIncome ? "+ " : "- ") + amtStr);
        holder.amount.setTextColor(isIncome ? Color.parseColor("#2F9E44") : Color.parseColor("#C45B5B"));

        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(v.getContext(), TransactionDetailActivity.class);
            intent.putExtra("transaction_id", expense.getId());
            v.getContext().startActivity(intent);
        });
    }

    @Override
    public int getItemCount() {
        return data.size();
    }

    static class Holder extends RecyclerView.ViewHolder {
        TextView title, detail, amount;

        Holder(View v) {
            super(v);
            title = v.findViewById(R.id.rowTitle);
            detail = v.findViewById(R.id.rowDetail);
            amount = v.findViewById(R.id.rowAmount);
        }
    }
}
