package com.nutricon.qd;

import android.annotation.SuppressLint;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class HomeFragment extends Fragment {
    List<Product> productList;
    ProductsAdapter productsAdapter;
    RecyclerView recyclerView;
    private FirebaseFirestore db;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_home, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);

        db = FirebaseFirestore.getInstance();
        recyclerView = view.findViewById(R.id.recyclerView);
        productList = new ArrayList<>();
        productsAdapter = new ProductsAdapter(requireActivity(), requireContext(), productList);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        recyclerView.setLayoutManager(linearLayoutManager);
        readFirebase();
    }

    @SuppressLint("NotifyDataSetChanged")
    private void readFirebase () {
        db.collection("products").whereEqualTo("inStock", true)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            Product product = new Product(
                                    document.getId(),
                                    document.getString("title"),
                                    document.getString("price"),
                                    document.getString("image"),
                                    document.getBoolean("inStock"));
                            productList.add(product);
                        }
                        recyclerView.setAdapter(productsAdapter);
                        productsAdapter.notifyDataSetChanged();
                    }
                });
    }
}