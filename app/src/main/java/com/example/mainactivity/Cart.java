package com.example.noshnow;

import android.content.Intent;
import android.content.SharedPreferences;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;
public class CartActivity extends AppCompatActivity implements CartAdapter.OnBagChangedListener
{
    TextView lblTotal;
    CartAdapter cartAdapter;
    ArrayList<FoodItem> bagList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        lblTotal = findViewById(R.id.text_view_total);
        bagList = OrderBag.getInstance().getCartItems();

        RecyclerView recyclerView = findViewById(R.id.recycler_view_cart);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        cartAdapter = new CartAdapter(this, bagList, this);
        recyclerView.setAdapter(cartAdapter);

        updateTotalLabel();

        Button btnPlaceOrder = findViewById(R.id.button_confirm_order);
        btnPlaceOrder.setOnClickListener(view -> openPaymentDialog());
    }