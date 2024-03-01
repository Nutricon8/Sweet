package com.nutricon.qd;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.Button;

import androidx.annotation.NonNull;
import androidx.appcompat.app.AppCompatActivity;

import com.google.android.material.card.MaterialCardView;
import com.onesignal.OneSignal;

public class MainActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // OneSignal Initialization
        OneSignal.initWithContext(this, getString(R.string.Onesignal_Id));

        Button btnIndica = findViewById(R.id.btnOne);
        Button btnSativa = findViewById(R.id.btnTwo);

        MaterialCardView bagIndica = findViewById(R.id.bagIndica);
        MaterialCardView bagSativa = findViewById(R.id.bagSativa);

        Intent intent = new Intent(this, CheckoutActivity.class);
        btnIndica.setOnClickListener(v -> {
            intent.putExtra("name", "Indica");
            intent.putExtra("price", "50");
            startActivity(intent);
        });

        btnSativa.setOnClickListener(v -> {
            intent.putExtra("name", "Sativa");
            intent.putExtra("price", "100");
            startActivity(intent);
        });

        bagIndica.setOnClickListener(v -> {
            intent.putExtra("name", "Indica Bag");
            intent.putExtra("price", "1500");
            startActivity(intent);
        });
        bagSativa.setOnClickListener(v -> {
            intent.putExtra("name", "Sativa Bag");
            intent.putExtra("price", "3000");
            startActivity(intent);
        });
    }
    @Override
    public boolean onCreateOptionsMenu(Menu menu) {
        // Inflate the menu; this adds items to the action bar if it is present.
        getMenuInflater().inflate(R.menu.activity_main, menu);
        return true;
    }

    @SuppressLint("NonConstantResourceId")
    @Override
    public boolean onOptionsItemSelected(@NonNull MenuItem item) {
        Intent intent = new Intent(this, OrdersActivity.class);
        startActivity(intent);
        return true;
    }
}