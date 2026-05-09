package com.example.noshnow;

import android.content.SharedPreferences;
import android.content.Intent;

import android.widget.TextView;
import android.os.Bundle;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;
import android.widget.Toast;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.material.tabs.TabLayoutMediator;
import com.google.android.material.tabs.TabLayout;

//main screen having food catefories + a cart btn at bottom
public class MainActivity extends AppCompatActivity
{ 
    Button btnViewCart;
    @Override
    protected void onCreate(Bundle savedInstanceState)
    {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        //getting name from SP to greet user
        SharedPreferences prefs = getSharedPreferences("NoshNow", MODE_PRIVATE);
        String userName = prefs.getString("user_name", "Guest");

        
        TextView etgreeting = findViewById(R.greetings);
        etgreeting.setText("Hello, " + userName + "! What are you craving?");

        ViewPager2 viewPager = findViewById(R.menubyviewpager);
        MenuPagerAdapter pagerAdapter = new MenuPagerAdapter(this);
        viewPager.setAdapter(pagerAdapter);

        // Connecting TabLayout to ViewPager2 using mediator and set tab names
        TabLayout tabLayout = findViewById(R.menubytablayout);
        new TabLayoutMediator(tabLayout, viewPager, (tab, position) -> {
            if (position == 0)
            {
                tab.setText("Burgers");
            }
            else if (position == 1)
            {
                tab.setText("Deals");
            }
            else if (position == 2)
            {
                tab.setText("Drinks");
            }
            else if (position == 3)
            {
                tab.setText("Sauces");
            }
            else if (position == 4)
            {
                tab.setText("Sides");
            }
        }).attach();
        //viewcart
        btnViewCart = findViewById(R.viewcart);
        refreshCartCount();
        btnViewCart.setOnClickListener(view -> {
            if(OrderBag.getInstance().getItemCount() == 0)
            {
                Toast.makeText(this, "Your cart is empty!", Toast.LENGTH_SHORT).show();
            }
            else
            {
                startActivity(new Intent(MainActivity.this, CartActivity.class));
            }
        });
    }
    @Override
    protected void onResume() {
        super.onResume();
        refreshCartCount();
    }
    //updating cart button label to latest no of items
    public void refreshCartCount() {
        int count = OrderBag.getInstance().getItemCount();
        btnViewCart.setText("View Cart: (" + count + " items)");
    }
}