package com.nutricon.qd;
import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

import java.util.ArrayList;

public class SingleOrderActivity extends AppCompatActivity {
    private Order order;
    Button btnCancel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_single_order);

        btnCancel = findViewById(R.id.btnCancel);

        Intent intent = new Intent();
        int position = intent.getIntExtra("position", 0);
        OrderManager orderManager = new OrderManager(this);
        orderManager.loadOrders(this);
        ArrayList<Order> orderArrayList = orderManager.returnOrders();
        order = orderArrayList.get(position);

        setData();

        btnCancel.setOnClickListener(v -> {
            orderManager.cancelOrder(position);
        });
    }

    private void setData () {
        if(order.getStatus().equals("Cancelled") || order.getStatus().equals("Completed")){
            btnCancel.setVisibility(View.GONE);
        }
    }
}