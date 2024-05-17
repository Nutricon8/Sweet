package com.nutricon.qd;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.google.firebase.firestore.FirebaseFirestore;
import com.squareup.picasso.Picasso;

import java.util.List;

public class OrdersAdapter extends RecyclerView.Adapter<OrdersAdapter.ViewHolder> {
    private final Context context;
    private final Activity activity;
    private final List<Order> orderList;
    private final FirebaseFirestore db = FirebaseFirestore.getInstance();

    public OrdersAdapter(Activity activity, Context context, List<Order> orderList) {
        this.activity = activity;
        this.context = context;
        this.orderList = orderList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_order, parent, false);
        return new ViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        holder.setData(orderList.get(position));
        holder.itemView.setOnClickListener(v -> {
            Intent intent = new Intent(context, SingleOrderActivity.class);
            intent.putExtra("id", orderList.get(position).getId());
            activity.startActivity(intent);
        });

        holder.itemView.findViewById(R.id.btnRemove).setOnClickListener(v -> {
            db.collection("orders").document(orderList.get(position).getId())
                    .delete()
                    .addOnSuccessListener(aVoid -> {
                        Toast.makeText(context, "Order Deleted!", Toast.LENGTH_SHORT).show();
                    })
                    .addOnFailureListener(e -> Toast.makeText(context, "Failed to delete order!", Toast.LENGTH_SHORT).show());
        });
    }

    @Override
    public int getItemCount() {
        return orderList.size();
    }

    static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView image;
        TextView title;
        TextView amount;
        TextView price;
        TextView date;
        TextView status;
        ImageView btnRemove;
        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            image = itemView.findViewById(R.id.image);
            title = itemView.findViewById(R.id.title);
            amount = itemView.findViewById(R.id.amount);
            price = itemView.findViewById(R.id.price);
            date = itemView.findViewById(R.id.date);
            status = itemView.findViewById(R.id.status);
            btnRemove = itemView.findViewById(R.id.btnRemove);
        }

        void setData(Order order){
            switch (order.getPrice()) {
                case "50":
                    Picasso.get().load(R.drawable.indica).placeholder(R.drawable.indica).error(R.drawable.indica).into(image);
                    break;
                case "100":
                    Picasso.get().load(R.drawable.sativa).placeholder(R.drawable.sativa).error(R.drawable.sativa).into(image);
                    break;
                case "1500":
                    Picasso.get().load(R.drawable.indica_bag).placeholder(R.drawable.indica_bag).error(R.drawable.indica_bag).into(image);
                    break;
                default:
                    Picasso.get().load(R.drawable.sativa_bag).placeholder(R.drawable.sativa_bag).error(R.drawable.sativa_bag).into(image);
                    break;
            }
            title.setText(order.getTitle());
            amount.setText(order.getAmount() + " item(s)");
            price.setText("Ksh" + order.getPrice());
            date.setText(order.getDate());
            status.setText(order.getStatus());
        }
    }
}
