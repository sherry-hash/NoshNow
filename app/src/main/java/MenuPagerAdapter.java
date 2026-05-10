package com.example.noshnow;

import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

// this adapterr tell vievpager2 about which fragment to show for each tab-position
public class MenuPagerAdapter extends FragmentStateAdapter
{
    //total fagments for main menu
    private final int FRAGMENT_COUNT = 5;
    public MenuPagerAdapter(FragmentActivity fragmentActivity)
    {
        super(fragmentActivity);
    }

    // Called by ViewPager2 to get the correct fragment for a given tab position
    @Override
    public Fragment createFragment(int position)
    {
        if(position == 0)
        {
            return MenuFragment.newInstance("Burgers");
        }
        else if(position == 1)
        {
            return MenuFragment.newInstance("Deals");
        }

        else if(position == 2)
        {
            return MenuFragment.newInstance("Drinks");
        }
        else if(position == 3)
        {
            return MenuFragment.newInstance("Sauces");
        }
        else if(position == 4)
        {
            return MenuFragment.newInstance("Sides");
        }
        else
        {
            return MenuFragment.newInstance("Burgers");
        }
    }

    //tells vp2, the no of fragments
    @Override
    public int getItemCount()
    {
        return FRAGMENT_COUNT;
    }
}