package com.nutricon.qd;

import android.annotation.SuppressLint;
import android.content.Intent;
import android.os.Bundle;
import android.provider.Settings;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.text.Editable;
import android.text.InputFilter;
import android.text.TextWatcher;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

import com.google.firebase.firestore.FirebaseFirestore;

import java.util.HashMap;
import java.util.Map;
import java.util.Random;

public class CheckoutActivity extends AppCompatActivity {
    String textTitle;
    String textPrice;
    String textUsername;
    String textPhone;
    String textAmount;
    String textTotal;
    private FirebaseFirestore db;
    String unique;
    @SuppressLint("HardwareIds")
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

        db = FirebaseFirestore.getInstance();
        unique = Settings.Secure.getString(getContentResolver(), Settings.Secure.ANDROID_ID);

        TextView title = findViewById(R.id.title);
        TextView price = findViewById(R.id.price);
        EditText username = findViewById(R.id.username);
        EditText phone = findViewById(R.id.phone);
        EditText amount = findViewById(R.id.amount);
        CheckBox checkBox = findViewById(R.id.checkBox);
        TextView total = findViewById(R.id.total);
        Button btnPlaceOrder = findViewById(R.id.btnPlaceOrder);

        Intent intent = new Intent();
        textPrice = "50";//intent.getStringExtra("price");
        textTitle = "Indica";//intent.getStringExtra("name");

        price.setText(textPrice);
        title.setText(textTitle);

        phone.addTextChangedListener(new PhoneNumberFormattingTextWatcher());
        phone.setFilters(new InputFilter[]{ new InputFilter.LengthFilter(11)});
        amount.setFilters(new InputFilter[]{ new InputFilterMinMax("1", "50")});
        amount.addTextChangedListener(new TextWatcher() {
            @Override
            public void beforeTextChanged(CharSequence s, int start, int count, int after) {

            }

            @Override
            public void onTextChanged(CharSequence s, int start, int before, int count) {
                if(amount.length() != 0) {
                    textTotal = String.valueOf(setTotal(Integer.parseInt(amount.getText().toString()), Integer.parseInt(price.getText().toString()), checkBox.isChecked()));
                    total.setText(textTotal);
                }
            }

            @Override
            public void afterTextChanged(Editable s) {

            }
        });

        checkBox.setOnCheckedChangeListener((buttonView, isChecked) -> {
            if(amount.length() != 0) {
                textTotal = String.valueOf(setTotal(Integer.parseInt(amount.getText().toString()), Integer.parseInt(price.getText().toString()), isChecked));
                total.setText(textTotal);
            } else {
                textTotal = "";
                total.setText(textTotal);
            }
        });


        btnPlaceOrder.setOnClickListener(v -> {
            Notifications notifications = new Notifications(this);

            if (username.length() < 3) {
                username.setError("Enter a valid username 3-8");
                return;
            }
            textUsername = username.getText().toString();

            if (phone.length() < 10) {
                phone.setError("Enter a valid phone number 1-10");
                return;
            }
            textPhone = phone.getText().toString();

            if (amount.length() == 0 || amount.getText().toString().startsWith("-")) {
                Toast.makeText(this, "Enter a valid number 1-50", Toast.LENGTH_SHORT).show();
                return;
            }
            textAmount = amount.getText().toString();

            Map<String, Object> order = new HashMap<>();
            order.put("unique", unique);
            order.put("title", textTitle);
            order.put("price", textPrice);
            order.put("total", textTotal);
            order.put("amount", textAmount);
            order.put("username", textUsername);
            order.put("phone", textPhone);
            order.put("date", String.valueOf(System.currentTimeMillis()));
            order.put("status", "Pending");

            db.collection("orders")
                    .document(new Random().toString())
                    .set(order)
                    .addOnSuccessListener(unused -> {
                        Intent singleIntent = new Intent(CheckoutActivity.this, SingleOrderActivity.class);
                        notifications.init("Success!", "Order Created Successfully");
                        notifications.push();

                        Toast.makeText(CheckoutActivity.this, "Order Created Successfully", Toast.LENGTH_SHORT).show();
                        startActivity(singleIntent);
                    }).addOnFailureListener(e -> Toast.makeText(CheckoutActivity.this, "Error while trying to create your order!", Toast.LENGTH_SHORT).show());
        });
    }

    private int  setTotal(int amt, int price, boolean delivery) {
        int ttal = (amt * price);
        if(delivery) {
            ttal += 50;
        }
        return ttal;
    }
}