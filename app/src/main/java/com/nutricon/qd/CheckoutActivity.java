package com.nutricon.qd;

import androidx.appcompat.app.AppCompatActivity;

import android.content.Intent;
import android.os.Build;
import android.os.Bundle;
import android.telephony.PhoneNumberFormattingTextWatcher;
import android.text.Editable;
import android.text.InputFilter;
import android.text.Spanned;
import android.text.TextWatcher;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

public class CheckoutActivity extends AppCompatActivity {
    String textTitle;
    String textPrice;
    String textUsername;
    String textPhone;
    String textAmount;
    String textTotal;
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_checkout);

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

        OrderManager orderManager = new OrderManager(this);

        btnPlaceOrder.setOnClickListener(v -> {

            if(username.length() < 3) {
                username.setError("Enter a valid username 3-8");
                return;
            }
            textUsername = username.getText().toString();

            if(phone.length() < 10) {
                phone.setError("Enter a valid phone number 1-10");
                return;
            }
            textPhone = phone.getText().toString();

            if(amount.length() == 0 || amount.getText().toString().startsWith("-")) {
                Toast.makeText(this, "Enter a valid number 1-50", Toast.LENGTH_SHORT).show();
                return;
            }
            textAmount = amount.getText().toString();


            orderManager.createOrder(textTitle, textPrice, textTotal, textAmount, textUsername, textPhone);
            Toast.makeText(this, "Order Created Successfully", Toast.LENGTH_SHORT).show();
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