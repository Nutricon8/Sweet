package com.nutricon.qd;

import android.annotation.SuppressLint;
import android.os.Bundle;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import android.provider.Settings;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import com.google.firebase.firestore.FirebaseFirestore;
import com.google.firebase.firestore.QueryDocumentSnapshot;

import java.util.ArrayList;
import java.util.List;

public class OrdersFragment extends Fragment {
    List<Order> orderList;
    OrdersAdapter orderAdapter;
    RecyclerView recyclerView;
    private FirebaseFirestore db;
    private String unique;
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container,
                             Bundle savedInstanceState) {
        // Inflate the layout for this fragment
        return inflater.inflate(R.layout.fragment_orders, container, false);
    }

    @Override
    public void onViewCreated(@NonNull View view, @Nullable Bundle savedInstanceState) {
        super.onViewCreated(view, savedInstanceState);
        db = FirebaseFirestore.getInstance();
        unique = Settings.Secure.getString(requireActivity().getContentResolver(), Settings.Secure.ANDROID_ID);
        recyclerView = view.findViewById(R.id.recyclerView);

        orderList = new ArrayList<>();
        orderAdapter = new OrdersAdapter(requireActivity(), requireContext(), orderList);
        LinearLayoutManager linearLayoutManager = new LinearLayoutManager(requireContext());
        recyclerView.setLayoutManager(linearLayoutManager);
        readFirebase();
    }

    @SuppressLint("NotifyDataSetChanged")
    private void readFirebase () {
        db.collection("orders").whereEqualTo("unique", unique)
                .get()
                .addOnCompleteListener(task -> {
                    if (task.isSuccessful()) {
                        for (QueryDocumentSnapshot document : task.getResult()) {
                            Order order = new Order(
                                    document.getId(),
                                    document.getString("title"),
                                    document.getString("price"),
                                    document.getString("total"),
                                    document.getString("amount"),
                                    document.getString("username"),
                                    document.getString("phone"),
                                    document.getString("date"),
                                    document.getString("status"));
                            orderList.add(order);
                        }
                        recyclerView.setAdapter(orderAdapter);
                        orderAdapter.notifyDataSetChanged();
                    }
                });
    }
}