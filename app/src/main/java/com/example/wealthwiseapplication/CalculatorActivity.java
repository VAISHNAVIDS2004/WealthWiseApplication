package com.example.wealthwiseapplication;

import android.os.Bundle;

import androidx.appcompat.app.AppCompatActivity;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;
import com.google.android.material.tabs.TabLayoutMediator;

public class CalculatorActivity extends AppCompatActivity {

    TabLayout tabLayout;
    ViewPager2 viewPager;
    CalculatorPagerAdapter adapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_calculator);

        tabLayout = findViewById(R.id.tabLayout);
        viewPager = findViewById(R.id.viewPager);

        adapter = new CalculatorPagerAdapter(this);
        viewPager.setAdapter(adapter);

        // Attach TabLayout with ViewPager2
        new TabLayoutMediator(tabLayout, viewPager,
                (tab, position) -> {
                    switch(position) {
                        case 0: tab.setText("EMI"); break;
                        case 1: tab.setText("SIP"); break;
                        case 2: tab.setText("FD"); break;
                    }
                }).attach();
    }
}
