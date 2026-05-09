package com.example.noshnow;

import android.content.Intent;
import android.os.Bundle;
import android.content.SharedPreferences;
import android.view.View;
import android.view.LayoutInflater;
import android.widget.Button;
import android.widget.TextView;
import android.widget.EditText;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.appcompat.app.AlertDialog;
import androidx.recyclerview.widget.RecyclerView;
import androidx.recyclerview.widget.LinearLayoutManager;
import java.util.ArrayList;

//cart screen alongwith quantity buttons and confirm order
public class CartActivity extends AppCompatActivity implements CartAdapter.OnBagChangedListener
{
    TextView tvtotal;
    CartAdapter cartAdapter;
    ArrayList<FoodItem> bagList;

    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_cart);

        tvtotal = findViewById(R.id.carttotalprice);
        bagList = OrderBag.getInstance().getCartItems();

        RecyclerView recyclerView = findViewById(R.id.rv_cartitems);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        cartAdapter = new CartAdapter(this, bagList, this);
        recyclerView.setAdapter(cartAdapter);
        updateTotalLabel();

        Button button_placeorder = findViewById(R.id.confirmorder);
        button_placeorder.setOnClickListener(view -> openPaymentDialog());
    }

    // Here, this gets called automatcically by CartAdapter whenever order quantity changes
    @Override
    public void onBagChanged() {
        updateTotalLabel();
    }

    //again calculates & update total
    private void updateTotalLabel()
    {
        double total = OrderBag.getInstance().getTotal();
        tvtotal.setText("Total: Rs. " + (int) total);
    }

    // implementing custom payment dialogue ( for entering phone number )