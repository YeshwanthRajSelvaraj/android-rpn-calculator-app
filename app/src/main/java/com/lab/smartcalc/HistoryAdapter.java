package com.lab.smartcalc;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;
import java.util.List;


public class HistoryAdapter extends RecyclerView.Adapter<HistoryAdapter.ViewHolder> {
    private final List<HistoryItem> items;
    private final OnItemClickListener listener;

    public interface OnItemClickListener {
        void onItemClick(HistoryItem historyItem);
    }

    public HistoryAdapter(List<HistoryItem> items, OnItemClickListener listener) {
        this.items = items;
        this.listener = listener;
    }

    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_history, parent, false);
        return new ViewHolder(view);
    }

    public void onBindViewHolder(ViewHolder holder, int position) {
        final HistoryItem item = this.items.get(position);
        holder.tvExpr.setText(item.getExpression());
        holder.tvResult.setText("= " + item.getResult());
        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public final void onClick(View view) {
                HistoryAdapter.this.handle_onBindViewHolder_0(item, view);
            }
        });
    }

    
    public  void handle_onBindViewHolder_0(HistoryItem item, View v) {
        if (this.listener != null) {
            this.listener.onItemClick(item);
        }
    }

    public int getItemCount() {
        return this.items.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        TextView tvExpr;
        TextView tvResult;

        ViewHolder(View itemView) {
            super(itemView);
            this.tvExpr = (TextView) itemView.findViewById(R.id.tvHistoryExpr);
            this.tvResult = (TextView) itemView.findViewById(R.id.tvHistoryResult);
        }
    }
}
