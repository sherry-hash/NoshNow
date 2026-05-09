package com.example.noshnow;

import java.util.ArrayList;

//This class holds the cart's items throughout the NoshNow app session - A singleton class
public class CarrtManager {
    //single static (instance)
    private static OrderBag instance;

    //list for holding all cart items
    private ArrayList<FoodItem> bagList = new ArrayList<>();

    //private constructor to maintain the singleton design pattern
    private OrderBag() {
    }

    //rets the single existing instance, if it doesn' exist then it creates one
    public static CarrtManager getInstance() {
        if (instance == null) {
            instance = new CarrtManager();
        }
        return instance;
    }

    //add an item to cart, just increase quantitiy +1 if already in cart
    public void addItem(FoodItem item) {
        for (FoodItem existing : bagList) {
            if (existing.getName().equals(item.getName())) {
                existing.setQuantity(existing.getQuantity() + 1);
                return;
            }
        }
        //item not already so add it
        bagList.add(item);
    }

    //clears cart after confirm order
    public void clearCart() {
        bagList.clear();
    }

    //returns the items list from cart
    public ArrayList<FoodItem> getCartItems() {
        return bagList;
    }
    //finding total price of all cart items
    public float getTotal()
    {
        float totalprice = 0;
        for (FoodItem item : bagList) {
            totalprice += item.getPrice() * item.getQuantity();
        }
        return totalprice;
    }

    //ret item count individual
    public int getItemCount() {
        int count = 0;
        for (FoodItem item : bagList)
        {
            count += item.getQuantity();
        }
        return count;
    }
}