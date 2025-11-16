package com.example.wealthwiseapplication;

import androidx.annotation.NonNull;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.FragmentActivity;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class CalculatorPagerAdapter extends FragmentStateAdapter {

    public CalculatorPagerAdapter(@NonNull FragmentActivity fragmentActivity) {
        super(fragmentActivity);
    }

    @NonNull
    @Override
    public Fragment createFragment(int position) {
        switch (position) {
            case 0: return new EmiCalculatorFragment();
            case 1: return new SipCalculatorFragment();
            case 2: return new FdCalculatorFragment();
            default: return new EmiCalculatorFragment();
        }
    }

    @Override
    public int getItemCount() {
        return 3; // 3 calculators
    }
}
