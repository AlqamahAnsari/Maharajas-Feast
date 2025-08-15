package com.example.maharajasfeast.ui.home;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.maharajasfeast.R;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment implements MenuAdapter.OnMenuClickListener {

    private RecyclerView recyclerView;
    private androidx.appcompat.widget.SearchView searchView;
    private MenuAdapter adapter;

    public View onCreateView(@NonNull LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View root = inflater.inflate(R.layout.fragment_home, container, false);

        recyclerView = root.findViewById(R.id.recyclerViewMenu);
        searchView = root.findViewById(R.id.searchView);

        recyclerView.setLayoutManager(new LinearLayoutManager(getContext()));

        // sample data (use real images later)
        List<MenuItem> menu = new ArrayList<>();
        menu.add(new MenuItem("Shahi Paneer", "Rich paneer curry with creamy gravy", "₹250", R.drawable.shahi_paneer));
        menu.add(new MenuItem("Hyderabadi Biryani", "Fragrant basmati rice with royal spices", "₹300", R.drawable.biryani));
        menu.add(new MenuItem("Gulab Jamun", "Warm milk-solid dumplings in sugar syrup", "₹120", R.drawable.gulab_jamun));
        menu.add(new MenuItem("Butter Naan", "Soft leavened bread with butter", "₹50", R.drawable.butternaan));

        adapter = new MenuAdapter(menu, this);
        recyclerView.setAdapter(adapter);

        // search filter
        searchView.setOnQueryTextListener(new androidx.appcompat.widget.SearchView.OnQueryTextListener() {
            @Override public boolean onQueryTextSubmit(String query) { adapter.getFilter().filter(query); return true; }
            @Override public boolean onQueryTextChange(String newText) { adapter.getFilter().filter(newText); return true; }
        });

        return root;
    }

    // clicks
    @Override public void onAddToCart(MenuItem item) {
        Toast.makeText(getContext(), item.getName() + " added to cart", Toast.LENGTH_SHORT).show();
        // TODO: write to a Cart (local list or Firestore) in next step
    }

    @Override public void onItemClick(MenuItem item) {
        Toast.makeText(getContext(), "Details: " + item.getName(), Toast.LENGTH_SHORT).show();
        // TODO: navigate to DishDetailsFragment with arguments
    }
}
