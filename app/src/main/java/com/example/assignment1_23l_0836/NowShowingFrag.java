package com.example.assignment1_23l_0836;

import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;

import androidx.fragment.app.Fragment;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

public class NowShowingFrag extends Fragment {

    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_list, container, false);

        RecyclerView rv = view.findViewById(R.id.rv);
        rv.setLayoutManager(new LinearLayoutManager(getContext()));

        ArrayList<Movie> list = new ArrayList<>();
        list.add(new Movie("Interstellar", "Sci-Fi", R.drawable.m1, false));
        list.add(new Movie("Batman", "Action", R.drawable.m2, false));
        list.add(new Movie("Avatar", "Fantasy", R.drawable.m3, false));

        rv.setAdapter(new MovieAdapter(list, (MainActivity) getActivity()));

        return view;
    }
}