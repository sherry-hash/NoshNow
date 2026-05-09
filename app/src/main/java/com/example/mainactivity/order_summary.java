package com.example.noshnow;

import android.os.Bundle;
import android.content.Intent;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.TextView;


//shows placed order details, summary and eta
public class OrderSummaryActivity extends AppCompatActivity
{
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        // retrive data here from cart through intents
        String orderId = getIntent().getStringExtra("order_id");
        double total = getIntent().getDoubleExtra("total", 0);
        String items = getIntent().getStringExtra("items");

        TextView tv_orderid_summary = findViewById(R.id.tv_orderid_atsummary);
        TextView tv_items_atsummary = findViewById(R.id.tv_orderitems_summary);
        TextView tv_total_atsummary = findViewById(R.id.tv_ordertotal_atsummary);
        Button btnBackToMenu = findViewById(R.id.btnback_to_menu);
        tv_orderid_summary.setText("Order #" + orderId);
        tv_items_atsummary.setText("Items: " + items);
        tv_total_atsummary.setText("Total: Rs. " + (int) total);

        btnBackToMenu.setOnClickListener(view -> {
            Intent i = new Intent(OrderSummaryActivity.this, MainActivity.class);
            i.setFlags(Intent.FLAG_ACTIVITY_CLEAR_TOP | Intent.FLAG_ACTIVITY_SINGLE_TOP);
            startActivity(i);
            finish();
        });
    }
}