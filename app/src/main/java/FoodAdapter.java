package com.example.noshnow;

import android.view.LayoutInflater;
import android.content.Context;
import android.view.MenuItem;
import android.view.ViewGroup;
import android.view.View;
import android.widget.ImageView;
import android.widget.Button;
import android.widget.Toast;
import android.widget.TextView;
import java.util.ArrayList;
import androidx.recyclerview.widget.RecyclerView;

//adapter connecting food item list to Rview rows on screen
public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.FoodItemViewHolder>
{ 
    private Context context;
    private ArrayList<MenuItem> foodList;
    public FoodAdapter(Context context, ArrayList<MenuItem> foodList) {
        this.context = context;
        this.foodList = foodList;
    }
    @Override
    public FoodItemViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(context).inflate(R.layout.menu_item_row, parent, false);
        return new FoodItemViewHolder(view);
    }

    //called for filling each row at position
    @Override
    public void onBindViewHolder(FoodItemViewHolder holder, int position) {
        FoodItem item = foodList.get(position);
        holder.tvname.setText(item.getName());
        holder.tvDescription.setText(item.getDescription());
        holder.tvPrice.setText("Rs. " + (int) item.getPrice());
        holder.imgFoodItem.setImageResource(item.getImageResId());

        // Handle Order button click to add this item to the cart
        holder.btnOrder.setOnClickListener(view -> {
            OrderBag.getInstance().addItem(new FoodItem(
                    item.getName(),
                    item.getDescription(),
                    item.getPrice(),
                    item.getImageResId()
            ));
            Toast.makeText(context, item.getName() + " added!", Toast.LENGTH_SHORT).show();
        });
    }

    // Returns total number of rows to display
    @Override
    public int getItemCount() {
        return foodList.size();
    }

    // ViewHolder caches references to the views inside each row
    static class FoodItemViewHolder extends RecyclerView.ViewHolder
    {
        ImageView imgFoodItem;
        TextView tvname, tvDescription, tvPrice;
        Button btnOrder;
        public FoodItemViewHolder(View fooditemView)
        {
            super(fooditemView);
            tvname = fooditemView.findViewById(R.id.foodname);
            tvDescription = fooditemView.findViewById(R.id.fooddescription);
            tvPrice = fooditemView.findViewById(R.id.foodprice);
            imgFoodItem = fooditemView.findViewById(R.id.foodimage);
            btnOrder = fooditemView.findViewById(R.id.addtocart);
        }
    }
}