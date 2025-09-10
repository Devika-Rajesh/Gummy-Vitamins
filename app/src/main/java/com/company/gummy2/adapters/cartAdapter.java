package com.company.gummy2.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.localbroadcastmanager.content.LocalBroadcastManager;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.company.gummy2.R;
import com.company.gummy2.models.cartModels;

import java.util.List;

public class cartAdapter extends RecyclerView.Adapter<cartAdapter.ViewHolder> {

    Context context;
    List<cartModels> cartModelsList;
    int totalPrice=0;

    public cartAdapter(Context context, List<cartModels> cartModelsList) {
        this.context = context;
        this.cartModelsList = cartModelsList;
    }

    @NonNull
    @Override
    public cartAdapter.ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.activity_cart_view,parent,false));
    }

    @Override
    public void onBindViewHolder(@NonNull cartAdapter.ViewHolder holder, int position) {
        Glide.with(context).load(cartModelsList.get(position).getImageUrl()).into(holder.btl1);
        holder.productName.setText(cartModelsList.get(position).getProductName());
        holder.productPrice.setText(cartModelsList.get(position).getProductPrice());
        holder.totalPrice.setText(String.valueOf(cartModelsList.get(position).getTotalPrice()));
        holder.totalQuantity.setText(cartModelsList.get(position).getTotalQuantity());

        totalPrice = totalPrice+cartModelsList.get(position).getTotalPrice();
        Intent intent = new Intent("My Total Amount");
        intent.putExtra("Total Amount", totalPrice);
        LocalBroadcastManager.getInstance(context).sendBroadcast(intent);

    }

    @Override
    public int getItemCount() {
        return cartModelsList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder {
        TextView productName, totalQuantity, productPrice, totalPrice;
        ImageView btl1;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            productName = itemView.findViewById(R.id.productName);
            totalQuantity = itemView.findViewById(R.id.totalQuantity);
            productPrice = itemView.findViewById(R.id.productPrice);
            totalPrice = itemView.findViewById(R.id.totalPrice);
            btl1 = itemView.findViewById(R.id.btl1);
        }
    }
}
