package com.nutricon.qd;

import static android.content.Context.MODE_PRIVATE;

import android.content.Context;
import android.content.SharedPreferences;
import android.widget.Toast;

import com.google.common.reflect.TypeToken;
import com.google.gson.Gson;

import java.lang.reflect.Type;
import java.util.ArrayList;

public class OrderManager {
    private ArrayList<Order> orderArrayList;
    private Context context;

    public OrderManager(Context context) {
        this.context = context;
    }

    //Notifications notifications = new Notifications(context);

    public void loadOrders(Context context) {
        SharedPreferences sharedPreferences = context.getSharedPreferences("shared_preferences", MODE_PRIVATE);
        Gson gson = new Gson();
        String json = sharedPreferences.getString("orders", null);
        Type type = new TypeToken<ArrayList<Order>>() {}.getType();
        orderArrayList = gson.fromJson(json, type);
        if (orderArrayList == null) {
            orderArrayList = new ArrayList<>();
        }
    }

    private void saveOrder() {
        SharedPreferences sharedPreferences = context.getSharedPreferences("shared_preferences", MODE_PRIVATE);
        SharedPreferences.Editor editor = sharedPreferences.edit();
        Gson gson = new Gson();
        String json = gson.toJson(orderArrayList);
        editor.putString("orders", json);
        editor.apply();
        Toast.makeText(context, "Saved Array List to Shared preferences. ", Toast.LENGTH_SHORT).show();
    }

    public void createOrder(String title, String price, String total, String amount, String username, String phone) {
        Order order = new Order(title, price, total, amount, username, phone, "Pending");
        orderArrayList.add(order);
        //saveOrder();
        orderArrayList.notify();
        //notifications.init("Order Placed", "Your Order Has Been Received");
        //notifications.push();
    }

    public void deleteOrder(int position){
        orderArrayList.remove(position);
        saveOrder();
        //notifications.init("Order Deleted", "Your Order Has Been Deleted" );
        //notifications.push();
    }

    public void cancelOrder(int id) {
        Order order = orderArrayList.get(id);
        order.setStatus("Cancelled");
        saveOrder();
        //notifications.init("Order Cancelled", "Your Order Has Been Cancelled");
        //notifications.push();
    }

    public ArrayList<Order> returnOrders() {
        return orderArrayList;
    }
}
