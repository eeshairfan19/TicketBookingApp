package com.example.assignment1_23l_0836;

import androidx.fragment.app.Fragment;
import androidx.viewpager2.adapter.FragmentStateAdapter;

public class ViewPagerAdapter extends FragmentStateAdapter {

    public ViewPagerAdapter(Fragment fragment) {
        super(fragment);
    }

    @Override
    public Fragment createFragment(int position) {
        if(position == 0)
            return new NowShowingFrag();
        else
            return new ComingSoonFrag();
    }

    @Override
    public int getItemCount() {
        return 2;
    }
}