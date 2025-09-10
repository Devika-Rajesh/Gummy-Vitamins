package com.company.gummy2.adapters;

import android.content.Context;
import android.content.Intent;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.bumptech.glide.Glide;
import com.company.gummy2.R;
import com.company.gummy2.details;
import com.company.gummy2.models.bunModels;


import java.util.List;

public class bunAdapter extends RecyclerView.Adapter<bunAdapter.ViewHolder> {
    private final Context context;
    private final List<bunModels> bunModelsList;

    public bunAdapter(Context context, List<bunModels> bunModelsList) {
        this.context = context;
        this.bunModelsList = bunModelsList;
    }

    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new ViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.bund_view,parent,false));
    }


    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        Glide.with(context).load(bunModelsList.get(position).getImg_url()).into(holder.btl1);
        holder.pro_name.setText(bunModelsList.get(position).getPro_name());
        holder.pro_desc.setText(bunModelsList.get(position).getPro_desc());
        holder.pro_price.setText(String.valueOf(bunModelsList.get(position).getPro_price()));

        holder.itemView.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                int clickedPosition = holder.getAdapterPosition();
                if (clickedPosition != RecyclerView.NO_POSITION) {
                    Intent intent = new Intent(context, details.class);
                    intent.putExtra("detail", bunModelsList.get(clickedPosition));
                    context.startActivity(intent);
                }
            }
        });


    }

    @Override
    public int getItemCount() {
        return bunModelsList.size();
    }

    public class ViewHolder extends RecyclerView.ViewHolder{

        ImageView btl1;
        TextView pro_name,pro_desc,pro_price;
        public ViewHolder(@NonNull View itemView){
            super(itemView);

            btl1= itemView.findViewById(R.id.btl1);
            pro_name=itemView.findViewById(R.id.pro_name);
            pro_desc=itemView.findViewById(R.id.pro_desc);
            pro_price=itemView.findViewById(R.id.pro_price);

        }
    }
}
