package com.example.noshnow;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.TextView;
import androidx.recyclerview.widget.RecyclerView;

import com.example.mainactivity.R;

import java.util.ArrayList;

//Adapter for displaying items in cart recycler view
public class CarrtAdapter extends RecyclerView.Adapter<CarrtAdapter.CartViewHolder>
{
    private OnBagChangedListener listener;
    private Context context;
    private ArrayList<MenuItem> bagList;
    //interface, when cart changes, to notify cartactivity
    public interface OnBagChangedListener
    {
        void onBagChanged();
    }

    public CarrtAdapter(Context context, ArrayList<MenuItem> bagList, OnBagChangedListener listener)
    {
        this.listener = listener;
        this.context = context;
        this.bagList = bagList;
    }
    @Override
    public CartViewHolder onCreateViewHolder(ViewGroup parent, int viewType)
    {
        View view = LayoutInflater.from(context).inflate(R.layout.cart_item_look, parent, false);
        return new CartViewHolder(view);
    }

    //handling + - and filling cart row with data
    @Override
    public void onBindViewHolder(CartViewHolder holder, int position)
    {
        MenuItem item = bagList.get(position);
        holder.tv_cart_itemName.setText(item.getName());
        holder.tv_cart_itemPrice.setText("Rs. " + (int)(item.getPrice() * item.getQuantity()));
        holder.tv_quantitiy.setText(String.valueOf(item.getQuantity()));

        // Plus button increases this items quantity by 1
        holder.btnPlus.setOnClickListener(v -> {
            item.setQuantity(item.getQuantity() + 1);
            notifyItemChanged(position);
            listener.onBagChanged();
        });

        // Minus button decreases quantity or removes item if quantity reaches 0
        holder.btnMinus.setOnClickListener(v -> {
            if (item.getQuantity() > 1) {
                item.setQuantity(item.getQuantity() - 1);
                notifyItemChanged(position);
            } else {
                bagList.remove(position);
                notifyItemRemoved(position);
            }
            listener.onBagChanged();
        });
    }

    // Returns number of items in the cart list
    @Override
    public int getItemCount() {
        return bagList.size();
    }
    static class CartViewHolder extends RecyclerView.ViewHolder {
        TextView tv_cart_itemName, tv_cart_itemPrice, tv_quantitiy;
        Button btnPlus, btnMinus;

        public CartViewHolder(View itemView) {
            super(itemView);
            tv_cart_itemName = itemView.findViewById(R.id.tv_itemName);
            tv_cart_itemPrice = itemView.findViewById(R.id.tv_itemPrice);
            tv_quantitiy = itemView.findViewById(R.id.itemquantity);
            btnPlus = itemView.findViewById(R.id.increaseitemcount);
            btnMinus = itemView.findViewById(R.id.decreaseitemcount);
        }
    }
}