package com.nutricon.qd;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;

import androidx.appcompat.app.AppCompatActivity;

public class SingleOrderActivity extends AppCompatActivity {
    Button btnCancel;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_single_order);

        btnCancel = findViewById(R.id.btnCancel);

        //Intent intent = new Intent();
        //int position = intent.getIntExtra("position", 0);

        setData();

        btnCancel.setOnClickListener(v -> {

        });
    }

    private void setData () {
        //if(order.getStatus().equals("Cancelled") || order.getStatus().equals("Completed")){
        //    btnCancel.setVisibility(View.GONE);
        //}
        btnCancel.setVisibility(View.GONE);
    }
}