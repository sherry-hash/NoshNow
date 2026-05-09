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

    //Here, this gets called automatcically by CartAdapter whenever order quantity changes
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
    private void openPaymentDialog() {
        View dialogView = LayoutInflater.from(this).inflate(R.layout.payment_dialog, null);

        AlertDialog.Builder builder = new AlertDialog.Builder(this)
                .setTitle("Complete Payment")
                .setView(dialogView);
        AlertDialog dialog = builder.create();

        EditText paymentphone = dialogView.findViewById(R.id.paymentdialogue_phonenumber);
        Button btnCancel = dialogView.findViewById(R.id.cancel_payment);
        Button btnPay = dialogView.findViewById(R.id.payment);

        //phone to spref
        SharedPreferences prefs = getSharedPreferences("NoshNow", MODE_PRIVATE);
        paymentphone.setText(prefs.getString("user_phone", ""));

        btnPay.setOnClickListener(v -> {
            String phone = paymentphone.getText().toString().trim();

            if (phone.isEmpty())
            {
                Toast.makeText(this, "Please Enter your phone number", Toast.LENGTH_SHORT).show();
                return;
            }

            // Building order summary string for the database (SQLite)
            StringBuilder summary = new StringBuilder();
            for (FoodItem item : bagList) {
                summary.append(item.getName()).append(" x").append(item.getQuantity()).append(", ");
            }

            float billtotal = OrderBag.getInstance().getTotal();
            String orderId = "NN" + (int)(Math.random() * 9000 + 1000);
            //saving order in db
            NoshDB db = new NoshDB(this);
            boolean saved = db.insertOrder(orderId, summary.toString(), billtotal, phone);
            if (saved)
            {
                dialog.dismiss();
                OrderBag.getInstance().clearCart();
                Intent intent = new Intent(CartActivity.this, OrderSummaryActivity.class);
                intent.putExtra("total", total);
                intent.putExtra("order_id", orderId);
                intent.putExtra("items", summary.toString());
                startActivity(intent);
                finish();
            }
            else
            {
                Toast.makeText(this, "Error placing the order.Please Try again.", Toast.LENGTH_SHORT).show();
            }
        });
        btnCancel.setOnClickListener(v -> dialog.dismiss());
        dialog.show();
    }
}