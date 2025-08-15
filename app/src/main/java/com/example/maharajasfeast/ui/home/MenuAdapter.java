package com.example.maharajasfeast.ui.home;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Filter;
import android.widget.Filterable;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.maharajasfeast.R;

import java.util.ArrayList;
import java.util.List;

public class MenuAdapter extends RecyclerView.Adapter<MenuAdapter.MenuViewHolder> implements Filterable {

    public interface OnMenuClickListener {
        void onAddToCart(MenuItem item);
        void onItemClick(MenuItem item);
    }

    private List<MenuItem> data;          // filtered list
    private final List<MenuItem> allData; // original list
    private final OnMenuClickListener listener;

    public MenuAdapter(List<MenuItem> items, OnMenuClickListener listener) {
        this.data = new ArrayList<>(items);
        this.allData = new ArrayList<>(items);
        this.listener = listener;
    }

    @NonNull
    @Override
    public MenuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View v = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_menu, parent, false);
        return new MenuViewHolder(v);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuViewHolder h, int position) {
        MenuItem item = data.get(position);
        h.textName.setText(item.getName());
        h.textDesc.setText(item.getDescription());
        h.textPrice.setText(item.getPrice());
        h.imageDish.setImageResource(item.getImageResId());

        h.itemView.setOnClickListener(v -> {
            if (listener != null) listener.onItemClick(item);
        });
        h.btnAdd.setOnClickListener(v -> {
            if (listener != null) listener.onAddToCart(item);
        });
    }

    @Override public int getItemCount() { return data.size(); }

    static class MenuViewHolder extends RecyclerView.ViewHolder {
        TextView textName, textDesc, textPrice;
        ImageView imageDish;
        Button btnAdd;
        MenuViewHolder(@NonNull View itemView) {
            super(itemView);
            textName = itemView.findViewById(R.id.textDishName);
            textDesc = itemView.findViewById(R.id.textDishDesc);
            textPrice = itemView.findViewById(R.id.textDishPrice);
            imageDish = itemView.findViewById(R.id.imageDish);
            btnAdd = itemView.findViewById(R.id.btnAddToCart);
        }
    }

    // --- Search filtering ---
    @Override
    public Filter getFilter() {
        return new Filter() {
            @Override protected FilterResults performFiltering(CharSequence constraint) {
                String q = constraint == null ? "" : constraint.toString().toLowerCase().trim();
                List<MenuItem> filtered = new ArrayList<>();
                if (q.isEmpty()) {
                    filtered.addAll(allData);
                } else {
                    for (MenuItem m : allData) {
                        if (m.getName().toLowerCase().contains(q) ||
                                m.getDescription().toLowerCase().contains(q)) {
                            filtered.add(m);
                        }
                    }
                }
                FilterResults r = new FilterResults();
                r.values = filtered;
                return r;
            }

            @SuppressWarnings("unchecked")
            @Override protected void publishResults(CharSequence constraint, FilterResults results) {
                data = (List<MenuItem>) results.values;
                notifyDataSetChanged();
            }
        };
    }
}
