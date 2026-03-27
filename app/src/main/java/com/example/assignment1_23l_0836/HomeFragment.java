package com.example.assignment1_23l_0836;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.widget.ViewPager2;

import com.google.android.material.tabs.TabLayout;

public class HomeFragment extends Fragment {

    TabLayout tabLayout;
    ViewPager2 viewPager;

    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {
        View view = inflater.inflate(R.layout.fragment_home, container, false);

        tabLayout = view.findViewById(R.id.tabLayout);
        viewPager = view.findViewById(R.id.viewPager);

        viewPager.setAdapter(new ViewPagerAdapter(this));

        tabLayout.addTab(tabLayout.newTab().setText("Now Showing"));
        tabLayout.addTab(tabLayout.newTab().setText("Coming Soon"));

        tabLayout.addOnTabSelectedListener(new TabLayout.OnTabSelectedListener() {
            public void onTabSelected(TabLayout.Tab tab) {
                viewPager.setCurrentItem(tab.getPosition());
            }
            public void onTabUnselected(TabLayout.Tab tab) {}
            public void onTabReselected(TabLayout.Tab tab) {}
        });

        viewPager.registerOnPageChangeCallback(new ViewPager2.OnPageChangeCallback() {
            public void onPageSelected(int position) {
                tabLayout.selectTab(tabLayout.getTabAt(position));
            }
        });

        setHasOptionsMenu(true);
        return view;
    }
    public void onCreateOptionsMenu(Menu m,MenuInflater i){
        i.inflate(R.menu.menu_home,m);
    }

    public boolean onOptionsItemSelected(MenuItem item){
        if(item.getItemId()==R.id.last){
            String d=requireActivity()
                    .getSharedPreferences("sp",0)
                    .getString("data","No previous booking");

            new androidx.appcompat.app.AlertDialog.Builder(getContext())
                    .setTitle("Last Booking")
                    .setMessage(d).show();
        }
        return true;
    }
}